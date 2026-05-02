import request from './request'

export function getCategories() { return request.get('/accounting/categories') }
export function createCategory(data) { return request.post('/accounting/categories', data) }
export function getTransactions(params) { return request.get('/accounting/transactions', { params }) }
export function createTransaction(data) { return request.post('/accounting/transactions', data) }
export function deleteTransaction(id) { return request.delete(`/accounting/transactions/${id}`) }
export function getMonthlySummary(month) { return request.get('/accounting/summary', { params: { month } }) }
export function setBudget(data) { return request.post('/accounting/budget', data) }
export function getBudget(month) { return request.get('/accounting/budget', { params: { month } }) }
