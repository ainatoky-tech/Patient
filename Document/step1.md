# Configuration de l'environnement :  
- création de maven-multiversion pour le projet
- copie de vscode-server dans le maven-multiversion
- créer les volumes pour chaque conteneur java , php , http(jsais pas pour le stockage de qrcode je crois ou des images )
```bash

# a refaire pour une mise à jour de vscode-server après update vscode


docker run --rm --entrypoint sh -v maven-multiversion:/data javasimple:1.0 -c "
mkdir -p /data/testFramework/java21/vscode-server && 
mkdir -p /data/testFramework/php/vscode-server/extensions &&  
mkdir -p /data/testFramework/http/cdn/patientPhoto && 
mkdir -p /data/testFramework/http/cdn/patientQrc && 
mkdir -p /data/testFramework/python/vscode-server/extensions
"


docker run --rm -it -v volume-web:/source -v maven-multiversion:/target alpine sh -c "
cp -a /source/vscode-server/. /target/testFramework/python/vscode-server/
"
```