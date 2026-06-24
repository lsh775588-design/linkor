import { WebView } from "react-native-webview";

const html = `
<!DOCTYPE html>
<html>
<head><meta name="viewport" content="width=device-width, initial-scale=1.0"></head>
<style>body {margin: 0}</style></head>
<body>
<script src="https://unpkg.com/three@0.149.0/build/three.min.js"></script>
<script>
  // 지구 텍스처
  const texture = new THREE.TextureLoader().load(
    "https://threejs.org/examples/textures/planets/earth_atmos_2048.jpg"
  );

  // Scene 생성
  const scene = new THREE.Scene();

  // 카메라 만들어서 배치하기
  const camera = new THREE.PerspectiveCamera(75, window.innerWidth / window.innerHeight, 0.1, 1000);
  camera.position.z = 2;

  // 투명 배경에 렌더링하기
  const renderer = new THREE.WebGLRenderer({ alpha: true, antialias: true });
  renderer.setSize(innerWidth, innerHeight);
  renderer.setClearColor(0x000000, 0);
  document.body.appendChild(renderer.domElement);

  // 조명
  scene.add(new THREE.AmbientLight(0xffffff, 0.8));
  const point = new THREE.PointLight(0xffffff, 1);
  point.position.set(5, 5, 5);
  scene.add(point);

  // 지구본 공 생성
  const globe = new THREE.Mesh(
    new THREE.SphereGeometry(1, 64, 64),
    new THREE.MeshStandardMaterial({ map: texture })
  );
  scene.add(globe);

  // 매 프레임마다 지구본 돌리기
  function animate() {
    requestAnimationFrame(animate);
    globe.rotation.y += 0.01;
    renderer.render(scene, camera);
  }
  animate();
</script>
</body>
</html>
`;

export default function GlobalWebview() {
  return (
    <WebView
      source={{ html }}
      style={{ backgroundColor: "transparent" }}
      scrollEnabled={false}
    />
  );
}
