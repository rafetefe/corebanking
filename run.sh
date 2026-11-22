docker compose down
./mvnw clean install -Dmaven.test.skip=true
docker container rm $(docker container ls -aq)
docker image rm $(docker image ls core* -q)
docker builder prune -a -f
docker compose up