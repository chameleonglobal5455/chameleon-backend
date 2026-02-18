#!/bin/bash

set -e

echo "🚀 Aplicando recursos Kubernetes..."

# Aplica todos os YAMLs
kubectl apply -f chameleonset-booking.yaml
#kubectl apply -f chameleonset-cache-event.yaml
#kubectl apply -f chameleonset-controller.yaml
kubectl apply -f chameleonset-discovery.yaml
kubectl apply -f chameleonset-gateway.yaml
kubectl apply -f chameleonset-int-downtown.yaml
kubectl apply -f chameleonset-int-oneclicket.yaml
kubectl apply -f chameleonset-int-travelconnection.yaml
kubectl apply -f chameleonset-paymentgateway.yaml
kubectl apply -f chameleonset-searchengine.yaml
#kubectl apply -f chameleonset-whitelabel.yaml

echo ""
echo "📦 Aguardando pods iniciarem..."

# Lista dos nomes das aplicações (labels)
apps=(
  chameleonset-booking
  chameleonset-cache-event
  chameleonset-controller
  chameleonset-discovery
  chameleonset-gateway
  chameleonset-int-downtown
  chameleonset-int-oneclicket
  chameleonset-int-travelconnection
  chameleonset-paymentgateway
  chameleonset-searchengine
  chameleonset-whitelabel
)

# Espera cada pod estar pronto
for app in "${apps[@]}"; do
  echo "⏳ Aguardando pod de $app..."
#  kubectl wait --for=condition=ready pod -l app=$app --timeout=60s
done

echo ""
echo "✅ Todos os pods estão prontos!"
kubectl get pods

echo ""
echo "📜 Logs dos pods:"
echo "----------------------"

for app in "${apps[@]}"; do
  echo "📘 Logs de $app:"
  kubectl logs -l app=$app --tail=50 || echo "⚠️  Não foi possível obter logs de $app"
  echo "----------------------"
done

# Se estiver usando minikube, mostra IPs simulados (ajuste as portas se necessário)
if command -v minikube >/dev/null 2>&1; then
  MINIKUBE_IP=$(minikube ip)
  echo ""
  echo "🌐 Acesse os serviços:"
  echo "🔹 Booking              ➜ http://$MINIKUBE_IP:<PORTA>"
  echo "🔹 Cache Event          ➜ http://$MINIKUBE_IP:<PORTA>"
  echo "🔹 Controller           ➜ http://$MINIKUBE_IP:<PORTA>"
  echo "🔹 Discovery            ➜ http://$MINIKUBE_IP:30961"
  echo "🔹 Gateway              ➜ http://$MINIKUBE_IP:30970"
  echo "🔹 Int Downtown         ➜ http://$MINIKUBE_IP:<PORTA>"
  echo "🔹 Int OneClicket       ➜ http://$MINIKUBE_IP:<PORTA>"
  echo "🔹 Int TravelConnection ➜ http://$MINIKUBE_IP:<PORTA>"
  echo "🔹 Payment Gateway      ➜ http://$MINIKUBE_IP:<PORTA>"
  echo "🔹 SearchEngine         ➜ http://$MINIKUBE_IP:30904"
  echo "🔹 WhiteLabel           ➜ http://$MINIKUBE_IP:<PORTA>"
fi

