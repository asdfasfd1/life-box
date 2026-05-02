import request from './request'
export function getPlans() { return request.get('/plans') }
export function createPlan(data) { return request.post('/plans', data) }
export function updatePlan(id, data) { return request.put(`/plans/${id}`, data) }
export function togglePlanStatus(id, status) { return request.put(`/plans/${id}/status`, null, { params: { status } }) }
export function deletePlan(id) { return request.delete(`/plans/${id}`) }
