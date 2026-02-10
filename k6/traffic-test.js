import http from "k6/http";
import { check, sleep } from "k6";

export const options = {
  stages: [
    { duration: "30s", target: 20 },
    { duration: "1m", target: 60 },
    { duration: "30s", target: 0 }
  ]
};

const baseUrl = __ENV.K6_TARGET || "http://localhost:8080";
const authToken = __ENV.K6_AUTH_TOKEN || "Bearer dev-token";

export default function () {
  const params = { headers: { Authorization: authToken } };

  const resA = http.get(`${baseUrl}/service-a/`, params);
  check(resA, { "service-a ok": (r) => r.status < 500 });

  const resB = http.get(`${baseUrl}/service-b/`, params);
  check(resB, { "service-b ok": (r) => r.status < 500 });

  sleep(1);
}