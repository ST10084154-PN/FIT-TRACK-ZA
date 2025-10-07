const request = require('supertest');
const app = require('../index');

test('GET /activities returns 200', async () => {
  const res = await request(app).get('/activities');
  expect(res.statusCode).toBe(200);
  expect(Array.isArray(res.body)).toBe(true);
});
