import { createRouter, createWebHistory } from 'vue-router'
import Dashboard from '../views/Dashboard.vue'
import Accounting from '../views/Accounting.vue'
import Items from '../views/Items.vue'
import Health from '../views/Health.vue'
import Plans from '../views/Plans.vue'
import Mood from '../views/Mood.vue'
import TimeTracking from '../views/TimeTracking.vue'
import Learning from '../views/Learning.vue'
import Contacts from '../views/Contacts.vue'

const routes = [
  { path: '/', component: Dashboard },
  { path: '/accounting', component: Accounting },
  { path: '/items', component: Items },
  { path: '/health', component: Health },
  { path: '/plans', component: Plans },
  { path: '/mood', component: Mood },
  { path: '/time', component: TimeTracking },
  { path: '/learning', component: Learning },
  { path: '/contacts', component: Contacts },
]

export default createRouter({
  history: createWebHistory(),
  routes
})
