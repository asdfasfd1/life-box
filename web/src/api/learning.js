import request from './request'
export function getProjects() { return request.get('/learning') }
export function getActiveProjects() { return request.get('/learning/active') }
export function createProject(data) { return request.post('/learning', data) }
export function updateProject(id, data) { return request.put(`/learning/${id}`, data) }
export function updateProgress(id, progress) { return request.put(`/learning/${id}/progress`, null, { params: { progress } }) }
export function deleteProject(id) { return request.delete(`/learning/${id}`) }
