#!/bin/bash

PROJECTS=(
  "chameleonset-booking"
  "chameleonset-cache-event"
  "chameleonset-controller"
  "chameleonset-discovery"
  "chameleonset-financial"
  "chameleonset-gateway"
  "chameleonset-int-downtown"
  "chameleonset-int-oneclicket"
  "chameleonset-int-travelconnection"
  "chameleonset-paymentgateway"
  "chameleonset-searchengine"
  "chameleonset-whitelabel"
)

for project in "${PROJECTS[@]}"; do
  echo "======================="
  echo "Building $project"
  echo "======================="

  cd "$project" || exit

  # Cria a tag baseada no nome do projeto
  TAG=$(echo "$project" | sed 's/^chameleonset-//')

  # Build da imagem
  docker build -t $project:build .

  # Tag final para o Docker Hub
  docker tag $project:build felipemartinschameleon/chameleonset:$TAG

  # Push para o Docker Hub
  docker push felipemartinschameleon/chameleonset:$TAG

  cd ..
done
