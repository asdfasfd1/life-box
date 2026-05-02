import request from './request'

export function saveSleep(data) { return request.post('/health/sleep', data) }
export function getSleep(params) { return request.get('/health/sleep', { params }) }
export function saveWeight(data) { return request.post('/health/weight', data) }
export function getWeight(params) { return request.get('/health/weight', { params }) }
export function saveCalorie(data) { return request.post('/health/calorie', data) }
export function getCalorie(params) { return request.get('/health/calorie', { params }) }
export function saveRating(data) { return request.post('/health/rating', data) }
export function getRating(params) { return request.get('/health/rating', { params }) }
export function getAverageRating(start, end) { return request.get('/health/rating/average', { params: { start, end } }) }
