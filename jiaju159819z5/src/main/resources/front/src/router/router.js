import VueRouter from 'vue-router'
//引入组件
import Index from '../pages'
import Home from '../pages/home/home'
import Login from '../pages/login/login'
import Register from '../pages/register/register'
import Center from '../pages/center/center'
import Messages from '../pages/messages/list'
import payList from '../pages/pay'

import jiatingchengyuanList from '../pages/jiatingchengyuan/list'
import jiatingchengyuanDetail from '../pages/jiatingchengyuan/detail'
import jiatingchengyuanAdd from '../pages/jiatingchengyuan/add'
import linshifangkeList from '../pages/linshifangke/list'
import linshifangkeDetail from '../pages/linshifangke/detail'
import linshifangkeAdd from '../pages/linshifangke/add'
import yunweizhichirenyuanList from '../pages/yunweizhichirenyuan/list'
import yunweizhichirenyuanDetail from '../pages/yunweizhichirenyuan/detail'
import yunweizhichirenyuanAdd from '../pages/yunweizhichirenyuan/add'
import changjingguanliList from '../pages/changjingguanli/list'
import changjingguanliDetail from '../pages/changjingguanli/detail'
import changjingguanliAdd from '../pages/changjingguanli/add'
import shebeileixingList from '../pages/shebeileixing/list'
import shebeileixingDetail from '../pages/shebeileixing/detail'
import shebeileixingAdd from '../pages/shebeileixing/add'
import shebeixinxiList from '../pages/shebeixinxi/list'
import shebeixinxiDetail from '../pages/shebeixinxi/detail'
import shebeixinxiAdd from '../pages/shebeixinxi/add'
import shebeikongzhiList from '../pages/shebeikongzhi/list'
import shebeikongzhiDetail from '../pages/shebeikongzhi/detail'
import shebeikongzhiAdd from '../pages/shebeikongzhi/add'
import changjingchufaList from '../pages/changjingchufa/list'
import changjingchufaDetail from '../pages/changjingchufa/detail'
import changjingchufaAdd from '../pages/changjingchufa/add'
import shebeiwentifankuiList from '../pages/shebeiwentifankui/list'
import shebeiwentifankuiDetail from '../pages/shebeiwentifankui/detail'
import shebeiwentifankuiAdd from '../pages/shebeiwentifankui/add'
import shebeiguzhangpaichaList from '../pages/shebeiguzhangpaicha/list'
import shebeiguzhangpaichaDetail from '../pages/shebeiguzhangpaicha/detail'
import shebeiguzhangpaichaAdd from '../pages/shebeiguzhangpaicha/add'

const originalPush = VueRouter.prototype.push
VueRouter.prototype.push = function push(location) {
	return originalPush.call(this, location).catch(err => err)
}

//配置路由
export default new VueRouter({
	routes:[
		{
      path: '/',
      redirect: '/index/home'
    },
		{
			path: '/index',
			component: Index,
			children:[
				{
					path: 'home',
					component: Home
				},
				{
					path: 'center',
					component: Center,
				},
				{
					path: 'pay',
					component: payList,
				},
				{
					path: 'messages',
					component: Messages
				},
				{
					path: 'jiatingchengyuan',
					component: jiatingchengyuanList
				},
				{
					path: 'jiatingchengyuanDetail',
					component: jiatingchengyuanDetail
				},
				{
					path: 'jiatingchengyuanAdd',
					component: jiatingchengyuanAdd
				},
				{
					path: 'linshifangke',
					component: linshifangkeList
				},
				{
					path: 'linshifangkeDetail',
					component: linshifangkeDetail
				},
				{
					path: 'linshifangkeAdd',
					component: linshifangkeAdd
				},
				{
					path: 'yunweizhichirenyuan',
					component: yunweizhichirenyuanList
				},
				{
					path: 'yunweizhichirenyuanDetail',
					component: yunweizhichirenyuanDetail
				},
				{
					path: 'yunweizhichirenyuanAdd',
					component: yunweizhichirenyuanAdd
				},
				{
					path: 'changjingguanli',
					component: changjingguanliList
				},
				{
					path: 'changjingguanliDetail',
					component: changjingguanliDetail
				},
				{
					path: 'changjingguanliAdd',
					component: changjingguanliAdd
				},
				{
					path: 'shebeileixing',
					component: shebeileixingList
				},
				{
					path: 'shebeileixingDetail',
					component: shebeileixingDetail
				},
				{
					path: 'shebeileixingAdd',
					component: shebeileixingAdd
				},
				{
					path: 'shebeixinxi',
					component: shebeixinxiList
				},
				{
					path: 'shebeixinxiDetail',
					component: shebeixinxiDetail
				},
				{
					path: 'shebeixinxiAdd',
					component: shebeixinxiAdd
				},
				{
					path: 'shebeikongzhi',
					component: shebeikongzhiList
				},
				{
					path: 'shebeikongzhiDetail',
					component: shebeikongzhiDetail
				},
				{
					path: 'shebeikongzhiAdd',
					component: shebeikongzhiAdd
				},
				{
					path: 'changjingchufa',
					component: changjingchufaList
				},
				{
					path: 'changjingchufaDetail',
					component: changjingchufaDetail
				},
				{
					path: 'changjingchufaAdd',
					component: changjingchufaAdd
				},
				{
					path: 'shebeiwentifankui',
					component: shebeiwentifankuiList
				},
				{
					path: 'shebeiwentifankuiDetail',
					component: shebeiwentifankuiDetail
				},
				{
					path: 'shebeiwentifankuiAdd',
					component: shebeiwentifankuiAdd
				},
				{
					path: 'shebeiguzhangpaicha',
					component: shebeiguzhangpaichaList
				},
				{
					path: 'shebeiguzhangpaichaDetail',
					component: shebeiguzhangpaichaDetail
				},
				{
					path: 'shebeiguzhangpaichaAdd',
					component: shebeiguzhangpaichaAdd
				},
			]
		},
		{
			path: '/login',
			component: Login
		},
		{
			path: '/register',
			component: Register
		},
	]
})
