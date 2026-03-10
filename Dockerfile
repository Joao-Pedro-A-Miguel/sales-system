FROM ubuntu:latest
LABEL authors="proj"

ENTRYPOINT ["top", "-b"]