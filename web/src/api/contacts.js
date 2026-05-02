import request from './request'
export function getContacts() { return request.get('/contacts') }
export function createContact(data) { return request.post('/contacts', data) }
export function updateContact(id, data) { return request.put(`/contacts/${id}`, data) }
export function recordContact(id) { return request.put(`/contacts/${id}/contact`) }
export function deleteContact(id) { return request.delete(`/contacts/${id}`) }
export function getOverdueContacts(months = 3) { return request.get('/contacts/overdue', { params: { months } }) }
