import request from './request'
export function getTimeRecords(date) { return request.get('/time', { params: { date } }) }
export function saveTimeRecord(data) { return request.post('/time', data) }
export function deleteTimeRecord(id) { return request.delete(`/time/${id}`) }
export function getWeeklyStats() { return request.get('/time/stats') }
export function getDailyRing(date) { return request.get('/time/daily-ring', { params: { date } }) }
