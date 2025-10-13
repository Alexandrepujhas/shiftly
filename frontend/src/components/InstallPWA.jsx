import React, { useState, useEffect } from 'react';
import './InstallPWA.css';

const InstallPWA = () => {
  const [installPrompt, setInstallPrompt] = useState(null);
  const [showInstallButton, setShowInstallButton] = useState(false);

  useEffect(() => {
    const handleBeforeInstallPrompt = (e) => {
      // Previne o prompt automático
      e.preventDefault();
      // Salva o evento para usar depois
      setInstallPrompt(e);
      // Mostra o botão de instalação
      setShowInstallButton(true);
    };

    window.addEventListener('beforeinstallprompt', handleBeforeInstallPrompt);

    // Verifica se já está instalado
    if (window.matchMedia('(display-mode: standalone)').matches) {
      setShowInstallButton(false);
    }

    return () => {
      window.removeEventListener('beforeinstallprompt', handleBeforeInstallPrompt);
    };
  }, []);

  const handleInstallClick = async () => {
    if (!installPrompt) return;

    // Mostra o prompt de instalação
    installPrompt.prompt();

    // Aguarda a escolha do usuário
    const { outcome } = await installPrompt.userChoice;

    if (outcome === 'accepted') {
      console.log('✅ PWA instalado com sucesso!');
    } else {
      console.log('❌ Usuário recusou a instalação');
    }

    // Limpa o prompt
    setInstallPrompt(null);
    setShowInstallButton(false);
  };

  if (!showInstallButton) return null;

  return (
    <div className="install-pwa-banner">
      <div className="install-pwa-content">
        <span className="install-pwa-icon">📱</span>
        <div className="install-pwa-text">
          <strong>Instalar Shiftly Pro</strong>
          <small>Acesse mais rápido pelo app</small>
        </div>
        <button onClick={handleInstallClick} className="install-pwa-button">
          Instalar
        </button>
      </div>
    </div>
  );
};

export default InstallPWA;






