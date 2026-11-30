# Configuration de l'environnement :  
- création de volume-framework pour le projet
- copie de vscode-server dans le volume-framework
- créer les volumes pour chaque conteneur java , php , http(jsais pas pour le stockage de qrcode je crois ou des images )
```bash

# a refaire pour une mise à jour de vscode-server après update vscode
docker volume delete volume-framework
docker volume create volume-framework

docker run --rm --entrypoint sh -v volume-framework:/data javasimple:1.0 -c "
mkdir -p /data/testFramework/java21/vscode-server && 
mkdir -p /data/testFramework/php/vscode-server/extensions &&  
mkdir -p /data/testFramework/http/cdn/patientPhoto && 
mkdir -p /data/testFramework/http/cdn/patientQrc
"

docker run --rm -it -v volume-web:/source -v volume-framework:/dest alpine sh -c "
cp -a  /source/vscode-server/. /dest/testFramework/java21/vscode-server/ && 
cp -a /source/vscode-server/. /dest/testFramework/php/vscode-server/
"

docker run --rm --entrypoint sh -v volume-framework:/data javasimple:1.0 -c "
mkdir -p /data/testFramework/python/vscode-server
"

docker run --rm -it -v volume-web:/source -v volume-framework:/dest alpine sh -c "
cp -a /source/vscode-server/. /dest/testFramework/python/vscode-server/
"
```