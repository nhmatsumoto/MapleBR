# Guia do Cliente Linux (Wine)

Este diretório contém os scripts necessários para rodar o cliente MapleStory v83 (.exe) nativamente no Linux.

## Requisitos
1. **Wine**: `sudo apt install wine`
2. **Winetricks**: `sudo apt install winetricks`

## Instalação
1. Copie todos os arquivos do seu cliente (incluindo as pastas `.wz` e o `localhost.exe`) para este diretório `client_linux/`.
2. Dê permissão de execução ao script:
   ```bash
   chmod +x start_client.sh
   ```
3. Instale as dependências de compatibilidade (necessário apenas uma vez):
   ```bash
   export WINEPREFIX=$(pwd)/.wine_maplestory
   winetricks vcrun2015 d3dx9 corefonts
   ```

## Como Jogar
Basta executar o script:
```bash
./start_client.sh
```

---
**Nota:** Este script utiliza um `WINEPREFIX` isolado dentro desta pasta para não interferir em outras instalações do Wine no seu sistema.
