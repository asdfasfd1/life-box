import request from './request'
export function saveMood(data) { return request.post('/mood', data) }
export function getMoodByMonth(year, month) { return request.get('/mood', { params: { year, month } }) }
export function getWeeklyAverage() { return request.get('/mood/weekly-average') }
