package com.shiftly.facial.service;

import com.shiftly.facial.dto.FaceDetectionRequest;
import com.shiftly.facial.dto.FaceDetectionResponse;
import com.shiftly.facial.dto.FaceEnrollmentRequest;
import com.shiftly.facial.dto.FaceEnrollmentResponse;
import com.shiftly.facial.dto.FaceVerificationRequest;
import com.shiftly.facial.dto.FaceVerificationResponse;
import com.shiftly.facial.model.FaceTemplate;
import com.shiftly.facial.model.FaceTemplateRepository;
import com.shiftly.shared.exception.BusinessException;
import org.opencv.core.Mat;
import org.opencv.core.MatOfRect;
import org.opencv.core.Rect;
import org.opencv.core.Size;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.Imgproc;
import org.opencv.objdetect.CascadeClassifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Base64;
import java.util.List;
import java.util.UUID;

/**
 * Serviço de reconhecimento facial
 * Implementa detecção, verificação e identificação facial com OpenCV
 */
@Service
public class FacialRecognitionService {
    
    private static final Logger logger = LoggerFactory.getLogger(FacialRecognitionService.class);
    
    @Autowired
    private FaceTemplateRepository faceTemplateRepository;
    
    @Autowired
    private FaceDetectionEngine faceDetectionEngine;
    
    @Autowired
    private FaceVerificationEngine faceVerificationEngine;
    
    @Value("${app.facial.recognition.threshold:0.6}")
    private double recognitionThreshold;
    
    @Value("${app.facial.recognition.min-face-size:30}")
    private int minFaceSize;
    
    @Value("${app.facial.recognition.max-face-size:300}")
    private int maxFaceSize;
    
    /**
     * Detecta faces em uma imagem
     */
    public FaceDetectionResponse detectFaces(FaceDetectionRequest request) {
        logger.info("Detectando faces na imagem");
        
        try {
            // Converte base64 para Mat
            Mat image = decodeBase64ToMat(request.getImageBase64());
            
            // Detecta faces
            List<Rect> faces = faceDetectionEngine.detectFaces(image);
            
            // Processa resultados
            FaceDetectionResponse response = new FaceDetectionResponse();
            response.setFaceCount(faces.size());
            response.setSuccess(faces.size() > 0);
            
            if (faces.size() > 0) {
                // Extrai template da primeira face
                Rect firstFace = faces.get(0);
                Mat faceRegion = new Mat(image, firstFace);
                
                // Gera template facial
                String template = faceVerificationEngine.extractTemplate(faceRegion);
                response.setFaceTemplate(template);
                response.setConfidence(0.9); // Confiança alta para detecção
            }
            
            logger.info("Detectadas {} faces", faces.size());
            return response;
            
        } catch (Exception e) {
            logger.error("Erro ao detectar faces", e);
            throw new BusinessException("FACE_DETECTION_ERROR", "Erro ao detectar faces: " + e.getMessage());
        }
    }
    
    /**
     * Cadastra template facial de um usuário
     */
    public FaceEnrollmentResponse enrollFace(FaceEnrollmentRequest request) {
        logger.info("Cadastrando template facial para usuário: {}", request.getUserId());
        
        try {
            // Detecta faces na imagem
            FaceDetectionResponse detection = detectFaces(
                new FaceDetectionRequest(request.getImageBase64())
            );
            
            if (!detection.isSuccess() || detection.getFaceCount() == 0) {
                throw new BusinessException("NO_FACE_DETECTED", "Nenhuma face detectada na imagem");
            }
            
            if (detection.getConfidence() < 0.7) {
                throw new BusinessException("LOW_QUALITY_FACE", "Qualidade da face insuficiente para cadastro");
            }
            
            // Verifica se já existe template para o usuário
            if (faceTemplateRepository.existsByUserId(request.getUserId())) {
                throw new BusinessException("FACE_ALREADY_ENROLLED", "Usuário já possui template facial cadastrado");
            }
            
            // Cria template facial
            FaceTemplate template = new FaceTemplate();
            template.setUserId(request.getUserId());
            template.setTemplate(detection.getFaceTemplate());
            template.setQuality(detection.getConfidence());
            template.setActive(true);
            
            faceTemplateRepository.save(template);
            
            logger.info("Template facial cadastrado com sucesso para usuário: {}", request.getUserId());
            
            return FaceEnrollmentResponse.builder()
                    .success(true)
                    .message("Template facial cadastrado com sucesso")
                    .quality(detection.getConfidence())
                    .build();
            
        } catch (Exception e) {
            logger.error("Erro ao cadastrar template facial", e);
            throw new BusinessException("FACE_ENROLLMENT_ERROR", "Erro ao cadastrar template facial: " + e.getMessage());
        }
    }
    
    /**
     * Verifica se uma face pertence a um usuário
     */
    public FaceVerificationResponse verifyFace(FaceVerificationRequest request) {
        logger.info("Verificando face para usuário: {}", request.getUserId());
        
        try {
            // Detecta faces na imagem
            FaceDetectionResponse detection = detectFaces(
                new FaceDetectionRequest(request.getImageBase64())
            );
            
            if (!detection.isSuccess() || detection.getFaceCount() == 0) {
                return FaceVerificationResponse.builder()
                        .success(false)
                        .message("Nenhuma face detectada")
                        .confidence(0.0)
                        .build();
            }
            
            // Busca template do usuário
            FaceTemplate userTemplate = faceTemplateRepository.findByUserIdAndActiveTrue(request.getUserId())
                    .orElseThrow(() -> new BusinessException("FACE_TEMPLATE_NOT_FOUND", "Template facial não encontrado para o usuário"));
            
            // Compara templates
            double similarity = faceVerificationEngine.compareTemplates(
                detection.getFaceTemplate(),
                userTemplate.getTemplate()
            );
            
            boolean verified = similarity >= recognitionThreshold;
            
            logger.info("Verificação facial - Usuário: {}, Similaridade: {}, Verificado: {}", 
                    request.getUserId(), similarity, verified);
            
            return FaceVerificationResponse.builder()
                    .success(verified)
                    .message(verified ? "Face verificada com sucesso" : "Face não corresponde ao usuário")
                    .confidence(similarity)
                    .threshold(recognitionThreshold)
                    .build();
            
        } catch (Exception e) {
            logger.error("Erro ao verificar face", e);
            throw new BusinessException("FACE_VERIFICATION_ERROR", "Erro ao verificar face: " + e.getMessage());
        }
    }
    
    /**
     * Identifica usuário por face
     */
    public FaceVerificationResponse identifyFace(String imageBase64) {
        logger.info("Identificando face");
        
        try {
            // Detecta faces na imagem
            FaceDetectionResponse detection = detectFaces(
                new FaceDetectionRequest(imageBase64)
            );
            
            if (!detection.isSuccess() || detection.getFaceCount() == 0) {
                return FaceVerificationResponse.builder()
                        .success(false)
                        .message("Nenhuma face detectada")
                        .confidence(0.0)
                        .build();
            }
            
            // Busca todos os templates ativos
            List<FaceTemplate> templates = faceTemplateRepository.findByActiveTrue();
            
            if (templates.isEmpty()) {
                return FaceVerificationResponse.builder()
                        .success(false)
                        .message("Nenhum template facial cadastrado")
                        .confidence(0.0)
                        .build();
            }
            
            // Compara com todos os templates
            double bestSimilarity = 0.0;
            UUID bestMatch = null;
            
            for (FaceTemplate template : templates) {
                double similarity = faceVerificationEngine.compareTemplates(
                    detection.getFaceTemplate(),
                    template.getTemplate()
                );
                
                if (similarity > bestSimilarity) {
                    bestSimilarity = similarity;
                    bestMatch = template.getUserId();
                }
            }
            
            boolean identified = bestSimilarity >= recognitionThreshold;
            
            logger.info("Identificação facial - Melhor similaridade: {}, Identificado: {}", 
                    bestSimilarity, identified);
            
            return FaceVerificationResponse.builder()
                    .success(identified)
                    .message(identified ? "Face identificada com sucesso" : "Face não identificada")
                    .confidence(bestSimilarity)
                    .threshold(recognitionThreshold)
                    .userId(bestMatch)
                    .build();
            
        } catch (Exception e) {
            logger.error("Erro ao identificar face", e);
            throw new BusinessException("FACE_IDENTIFICATION_ERROR", "Erro ao identificar face: " + e.getMessage());
        }
    }
    
    /**
     * Remove template facial de um usuário
     */
    public void removeFaceTemplate(UUID userId) {
        logger.info("Removendo template facial para usuário: {}", userId);
        
        FaceTemplate template = faceTemplateRepository.findByUserIdAndActiveTrue(userId)
                .orElseThrow(() -> new BusinessException("FACE_TEMPLATE_NOT_FOUND", "Template facial não encontrado"));
        
        template.setActive(false);
        faceTemplateRepository.save(template);
        
        logger.info("Template facial removido para usuário: {}", userId);
    }
    
    /**
     * Atualiza template facial de um usuário
     */
    public FaceEnrollmentResponse updateFaceTemplate(FaceEnrollmentRequest request) {
        logger.info("Atualizando template facial para usuário: {}", request.getUserId());
        
        // Remove template antigo
        removeFaceTemplate(request.getUserId());
        
        // Cadastra novo template
        return enrollFace(request);
    }
    
    /**
     * Converte base64 para Mat do OpenCV
     */
    private Mat decodeBase64ToMat(String base64Image) {
        try {
            byte[] imageBytes = Base64.getDecoder().decode(base64Image);
            return Imgcodecs.imdecode(new MatOfByte(imageBytes), Imgcodecs.IMREAD_COLOR);
        } catch (Exception e) {
            throw new BusinessException("IMAGE_DECODE_ERROR", "Erro ao decodificar imagem: " + e.getMessage());
        }
    }
}



