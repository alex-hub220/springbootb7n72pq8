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
	import yonghu from '@/views/modules/yonghu/list'
	import zichanleibie from '@/views/modules/zichanleibie/list'
	import zichanxinxi from '@/views/modules/zichanxinxi/list'
	import zichanshiyong from '@/views/modules/zichanshiyong/list'
	import zichanguihai from '@/views/modules/zichanguihai/list'
	import quxiaoshenqing from '@/views/modules/quxiaoshenqing/list'
	import zichandiaobo from '@/views/modules/zichandiaobo/list'
	import zichanbaoxiu from '@/views/modules/zichanbaoxiu/list'
	import weixiujilu from '@/views/modules/weixiujilu/list'
	import chexiaoweixiu from '@/views/modules/chexiaoweixiu/list'
	import zichanbaofei from '@/views/modules/zichanbaofei/list'
	import quxiaobaofei from '@/views/modules/quxiaobaofei/list'
	import baofeijilu from '@/views/modules/baofeijilu/list'
	import pandianjilu from '@/views/modules/pandianjilu/list'
	import caigouxinxi from '@/views/modules/caigouxinxi/list'
	import syslog from '@/views/modules/syslog/list'
	import users from '@/views/modules/users/list'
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
		path: '/yonghu',
		name: '用户',
		component: yonghu
	}
	,{
		path: '/zichanleibie',
		name: '资产类别',
		component: zichanleibie
	}
	,{
		path: '/zichanxinxi',
		name: '资产信息',
		component: zichanxinxi
	}
	,{
		path: '/zichanxinxistat',
		name: '资产信息统计',
		component: zichanxinxi
	}
	,{
		path: '/zichanshiyong',
		name: '资产使用',
		component: zichanshiyong
	}
	,{
		path: '/zichanguihai',
		name: '资产归还',
		component: zichanguihai
	}
	,{
		path: '/quxiaoshenqing',
		name: '取消申请',
		component: quxiaoshenqing
	}
	,{
		path: '/zichandiaobo',
		name: '资产调拨',
		component: zichandiaobo
	}
	,{
		path: '/zichanbaoxiu',
		name: '资产报修',
		component: zichanbaoxiu
	}
	,{
		path: '/weixiujilu',
		name: '维修记录',
		component: weixiujilu
	}
	,{
		path: '/weixiujilustat',
		name: '维修记录统计',
		component: weixiujilu
	}
	,{
		path: '/chexiaoweixiu',
		name: '撤销维修',
		component: chexiaoweixiu
	}
	,{
		path: '/zichanbaofei',
		name: '资产报废',
		component: zichanbaofei
	}
	,{
		path: '/quxiaobaofei',
		name: '取消报废',
		component: quxiaobaofei
	}
	,{
		path: '/baofeijilu',
		name: '报废记录',
		component: baofeijilu
	}
	,{
		path: '/pandianjilu',
		name: '盘点记录',
		component: pandianjilu
	}
	,{
		path: '/caigouxinxi',
		name: '采购信息',
		component: caigouxinxi
	}
	,{
		path: '/caigouxinxistat',
		name: '采购信息统计',
		component: caigouxinxi
	}
	,{
		path: '/syslog',
		name: '系统日志',
		component: syslog
	}
	,{
		path: '/users',
		name: '管理员',
		component: users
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
