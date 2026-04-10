	import Vue from 'vue';
//配置路由
	import VueRouter from 'vue-router'
	Vue.use(VueRouter);
//1.创建组件
	import Index from '@/views/index'
	import Home from '@/views/home'
	import Login from '@/views/login'
	import NotFound from '@/views/404'
	import UpdatePassword from '@/views/update-password'
	import pay from '@/views/pay'
	import register from '@/views/register'
	import center from '@/views/center'
	import jiatingchengyuan from '@/views/modules/jiatingchengyuan/list'
	import linshifangke from '@/views/modules/linshifangke/list'
	import yunweizhichirenyuan from '@/views/modules/yunweizhichirenyuan/list'
	import changjingguanli from '@/views/modules/changjingguanli/list'
	import shebeileixing from '@/views/modules/shebeileixing/list'
	import shebeixinxi from '@/views/modules/shebeixinxi/list'
	import shebeikongzhi from '@/views/modules/shebeikongzhi/list'
	import changjingchufa from '@/views/modules/changjingchufa/list'
	import users from '@/views/modules/users/list'
	import shebeiwentifankui from '@/views/modules/shebeiwentifankui/list'
	import shebeiguzhangpaicha from '@/views/modules/shebeiguzhangpaicha/list'
	import messages from '@/views/modules/messages/list'
import config from '@/views/modules/config/list'

//2.配置路由   注意：名字
export const routes = [{
	path: '/',
	name: '系统首页',
	component: Index,
	children: [{
		// 这里不设置值，是把main作为默认页面
		path: '/',
		name: '系统首页',
		component: Home,
		meta: {icon:'', title:'center', affix: true}
	}, {
		path: '/updatePassword',
		name: '修改密码',
		component: UpdatePassword,
		meta: {icon:'', title:'updatePassword'}
	}, {
		path: '/pay',
		name: '支付',
		component: pay,
		meta: {icon:'', title:'pay'}
	}, {
		path: '/center',
		name: '个人信息',
		component: center,
		meta: {icon:'', title:'center'}
	}
	,{
		path: '/jiatingchengyuan',
		name: '家庭成员',
		component: jiatingchengyuan
	}
	,{
		path: '/linshifangke',
		name: '临时访客',
		component: linshifangke
	}
	,{
		path: '/yunweizhichirenyuan',
		name: '运维支持人员',
		component: yunweizhichirenyuan
	}
	,{
		path: '/changjingguanli',
		name: '场景管理',
		component: changjingguanli
	}
	,{
		path: '/shebeileixing',
		name: '设备类型',
		component: shebeileixing
	}
	,{
		path: '/shebeixinxi',
		name: '设备信息',
		component: shebeixinxi
	}
	,{
		path: '/shebeikongzhi',
		name: '设备控制',
		component: shebeikongzhi
	}
	,{
		path: '/changjingchufa',
		name: '场景触发',
		component: changjingchufa
	}
	,{
		path: '/users',
		name: '家庭管理员',
		component: users
	}
	,{
		path: '/shebeiwentifankui',
		name: '设备问题反馈',
		component: shebeiwentifankui
	}
	,{
		path: '/shebeiguzhangpaicha',
		name: '设备故障排查',
		component: shebeiguzhangpaicha
	}
	,{
		path: '/messages',
		name: '系统问题',
		component: messages
	}
	,{
		path: '/config/:type',
		name: '配置管理',
		component: config
	}
	]
	},
	{
		path: '/login',
		name: 'login',
		component: Login,
		meta: {icon:'', title:'login'}
	},
	{
		path: '/register',
		name: 'register',
		component: register,
		meta: {icon:'', title:'register'}
	},
	{
		path: '*',
		component: NotFound
	}
]
//3.实例化VueRouter  注意：名字
const router = new VueRouter({
	mode: 'hash',
	/*hash模式改为history*/
	routes // （缩写）相当于 routes: routes
})
const originalPush = VueRouter.prototype.push
//修改原型对象中的push方法
VueRouter.prototype.push = function push(location) {
	return originalPush.call(this, location).catch(err => err)
}
export default router;
