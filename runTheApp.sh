./mvnw install -Dmaven.test.skip=true
docker container rm $(docker container ls -aq)
docker image rm $(docker image ls core* -q)
docker compose down
docker compose up