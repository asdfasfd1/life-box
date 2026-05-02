import request from './request'

export function getItems() { return request.get('/items') }
export function createItem(data) { return request.post('/items', data) }
export function updateItem(id, data) { return request.put(`/items/${id}`, data) }
export function deleteItem(id) { return request.delete(`/items/${id}`) }
export function getWarrantyExpiring() { return request.get('/items/warranty-expiring') }
export function getIdleItems() { return request.get('/items/idle') }
