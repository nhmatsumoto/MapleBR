#!/bin/bash

# Configurações do Wine
export WINEPREFIX="$(pwd)/.wine_maplestory"
export WINEDEBUG=-all
export WINEARCH=win32

# Verifica se o Wine está instalado
if ! command -v wine &> /dev/null; then
    echo "Erro: Wine não encontrado. Instale-o com: sudo apt install wine"
    exit 1
fi

# Parâmetro de checagem
if [ "$1" == "--check" ]; then
    echo "Wine está instalado e configurado corretamente."
    wine --version
    exit 0
fi

# Verifica se o executável existe
if [ ! -f "localhost.exe" ]; then
    echo "Erro: localhost.exe não encontrado na pasta client_linux."
    echo "Por favor, coloque o executável do jogo e os arquivos .wz aqui."
    exit 1
fi

echo "Iniciando MapleStory v83 via Wine..."
echo "WINEPREFIX: $WINEPREFIX"

# Executa o jogo
wine localhost.exe
