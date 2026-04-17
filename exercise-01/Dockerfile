# Build with: podman build -t git-registry.thm.de/praktische-informatik-2/exercises/pi2-exercise-01:latest .
FROM docker.io/library/alpine:3.23.4

# Install curl
RUN apk update \
    && apk add --no-cache curl \
    && rm -rf /var/cache/apk/*

# Create a non-root user account
RUN addgroup -g 1000 appgroup \
    && adduser -G appgroup -u 1000 -D ash

# Create files and folders
RUN mkdir -p /Kanto \
    && mkdir -p /Kanto/Route-1 \
    && mkdir -p /Kanto/Route-2 \
    && mkdir -p /Kanto/Orania-City/Truck \
    && mkdir -p /Kanto/Indigo-Plateau

COPY ./images/Lorelei.png   /Kanto/Indigo-Plateau/Lorelei.png
COPY ./images/Bruno.png     /Kanto/Indigo-Plateau/Bruno.png
COPY ./images/Agathe.png    /Kanto/Indigo-Plateau/Agathe.png
COPY ./images/Siegfried.png /Kanto/Indigo-Plateau/Siegfried.png

COPY ./files/Taubsi.md      /Kanto/Route-1/Taubsi.md
COPY ./files/Taubsi.md      /Kanto/Route-2/Taubsi.md
COPY ./files/Rattfratz.md   /Kanto/Route-1/Rattfratz.md
COPY ./files/Rattfratz.md   /Kanto/Route-2/Rattfratz.md
COPY ./files/Raupy.md       /Kanto/Route-2/Raupy.md
COPY ./files/Hornliu.md     /Kanto/Route-2/Hornliu.md
COPY ./files/Mew.md         /Kanto/Orania-City/Truck/Mew.md
COPY ./images/St_Anne.png   /Kanto/Orania-City/St_Anne.png
COPY ./files/Rivale.txt     /Kanto/Indigo-Plateau/Rivale.txt

RUN chown ash -R /Kanto
USER ash

# Change to Kanto dir
WORKDIR /Kanto
