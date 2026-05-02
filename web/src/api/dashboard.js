import request from './request'

export function getMonthlySummary(month) {
  return request.get('/accounting/summary', { params: { month } })
}
export function getWarrantyExpiring() {
  return request.get('/items/warranty-expiring')
}
export function getIdleItems() {
  return request.get('/items/idle')
}
export function getWeeklyMoodAverage() {
  return request.get('/mood/weekly-average')
}
export function getOverdueContacts(months = 3) {
  return request.get('/contacts/overdue', { params: { months } })
}
export function getWeeklyTimeStats() {
  return request.get('/time/stats')
}
export function getActiveLearningProjects() {
  return request.get('/learning/active')
}
