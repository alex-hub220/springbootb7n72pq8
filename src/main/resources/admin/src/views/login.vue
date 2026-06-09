<template>
	<div>
		<div class="login-container" :style="{'backgroundImage': indexBgUrl?`url(${$base.url + indexBgUrl})`:''}">
			<el-form class="login_form animate__animated animate__">
				<div class="login_form2">
					<div class="title-container">学校部门固定资产智能管理系统</div>
					<div v-if="loginType==1" class="list-item">
						<div class="lable">
							账号：
						</div>
						<input placeholder="请输入账号：" name="username" type="text" v-model="rulesForm.username">
					</div>
					<div v-if="loginType==1" class="list-item">
						<div class="lable">
							密码：
						</div>
						<div class="password-box">
							<input placeholder="请输入密码：" name="password" :type="showPassword?'text':'password'" v-model="rulesForm.password">
							<span class="icon iconfont" :class="showPassword?'icon-liulan13':'icon-liulan17'" @click="showPassword=!showPassword"></span>
						</div>
					</div>

					<div class="list-item select" v-if="roles.length>1&&loginType<=2">
						<div class="lable">
							角色：
						</div>
						<el-select v-model="rulesForm.role" placeholder="请选择角色：">
							<el-option v-if="loginType==1||(loginType==2&&item.role!='users')" v-for="item in roles" :key="item.roleName" :label="item.roleName" :value="item.roleName" />
						</el-select>
					</div>

		
					<div class="login-btn">
						<div class="login-btn1">
							<el-button v-if="loginType==1||loginType==3||loginType==4" type="primary" @click="login()" class="loginInBt">登录</el-button>
						</div>
						<div class="login-btn2">
							<el-button type="primary" @click="register('yonghu')" class="register">
								注册用户							</el-button>
						</div>
						<div class="login-btn3">
						</div>
					</div>
				</div>
				<div class="idea-box1">Hello~</div>
			</el-form>
		</div>
	</div>
</template>
<script>
	import 'animate.css'
	import menu from "@/utils/menu";
	export default {
		data() {
			return {
				verifyCheck2: false,
				flag: false,
				baseUrl:this.$base.url,
				loginType: 1,
				rulesForm: {
					username: "",
					password: "",
					role: "",
				},
				menus: [],
				roles: [],
				tableName: "",
				showPassword: false,
				indexBgUrl: '',
			};
		},
		mounted() {
			let menus = menu.list();
			this.menus = menus;

			for (let i = 0; i < this.menus.length; i++) {
				if (this.menus[i].hasBackLogin=='是') {
					this.roles.push(this.menus[i])
				}
			}

		},
		created() {
			this.$http.get('config/info?name=bLoginBackgroundImg',).then(rs=>{this.indexBgUrl = rs.data.data?rs.data.data.value:''})
		},
		destroyed() {
		},
		components: {
		},
		methods: {

			//注册
			register(tableName){
				this.$storage.set("loginTable", tableName);
				this.$router.push({path:'/register',query:{pageFlag:'register'}})
			},
			// 登陆
			login() {
				if(this.loginType==1) {

					if (!this.rulesForm.username) {
						this.$message.error("请输入用户名");
						return;
					}
					if (!this.rulesForm.password) {
						this.$message.error("请输入密码");
						return;
					}
					if(this.roles.length>1) {
						if (!this.rulesForm.role) {
							this.$message.error("请选择角色");
							return;
						}
					
						for (let i = 0; i < this.roles.length; i++) {
							if (this.roles[i].roleName == this.rulesForm.role) {
								this.tableName = this.roles[i].tableName;
							}
						}
					} else {
						this.tableName = this.roles[0].tableName;
						this.rulesForm.role = this.roles[0].roleName;
					}
				}
		
				this.loginPost()
			},
			loginPost() {
				this.$http({
					url: `${this.tableName}/login?username=${this.rulesForm.username}&password=${this.rulesForm.password}`,
					method: "post"
				}).then(({ data }) => {
					if (data && data.code === 0) {
						this.$storage.set("Token", data.token);
						this.$storage.set("role", this.rulesForm.role);
						this.$storage.set("sessionTable", this.tableName);
						this.$storage.set("adminName", this.rulesForm.username);
						this.$nextTick(()=>{
							this.$http({
								url: this.tableName + '/session',
								method: "get"
							}).then(({
								data
							}) => {
								if (data && data.code === 0) {
									if(this.tableName == 'yonghu') {
										this.$storage.set('headportrait',data.data.touxiang)
									}
									if(this.tableName == 'users') {
										this.$storage.set('headportrait',data.data.image)
									}
									this.$storage.set('userForm',JSON.stringify(data.data))
									this.$storage.set('userid',data.data.id);
								} else {
									let message = this.$message
									message.error(data.msg);
								}
								this.$router.replace({ path: "/" });
							});
						})
					}
					else {
						this.$message.error(data.msg);
					}
				});
			},
		}
	}
</script>

<style lang="scss" scoped>
.login-container {
	min-height: 100vh;
	position: relative;
	background-repeat: no-repeat;
	background-position: center center;
	background-size: cover;
	background: url(http://codegen.caihongy.cn/20250816/2abc320469804a3498fafd525cf0c898.png);
	background-repeat: no-repeat !important;
	background-size: cover !important;
	background: url(http://codegen.caihongy.cn/20250816/2abc320469804a3498fafd525cf0c898.png);
	display: flex;
	width: 100%;
	min-height: 100vh;
	justify-content: center;
	align-items: center;
	background-position: center bottom;
	position: realtive;

	.login_form {
		border-radius: 10px;
		padding: 40px 0px 20px;
		margin: 50px auto;
		z-index: 1;
		flex-direction: column;
		background: none;
		display: flex;
		width: 100%;
		align-items: flex-end;
		position: relative;
		flex-wrap: wrap;
		height: auto;
		.login_form2 {
			padding: 116px 0;
			margin: 0px auto;
			background: url(http://codegen.caihongy.cn/20250816/2742ee48a0374e81a8d220e0a79bd61f.png
      ) no-repeat center center / 100% 100%;
			width: 839px;
		}
		.title-container {
			top: -50px;
			color: #FFFFFF;
			left: 0;
			font-weight: 600;
			width: 100%;
			font-size: 32px;
			position: absolute;
			text-align: center;
			height: auto;
			order: -2;
		}
		.list-item {
			border-radius: 0px;
			padding: 0 0px;
			box-shadow: inset 0px 3px 6px 1px rgba(0,0,0,0.16);
			margin: 10px 186px;
			background: #fff;
			display: flex;
			width: calc(100% - 372px);
			align-items: center;
			.lable {
				color: #333;
				width: 100px;
				font-size: 16px;
				border-color: #d1d1d1;
				border-width: 0 0 0px;
				line-height: 44px;
				border-style: solid;
				text-align: right;
				height: 44px;
			}
			input {
				border: 0px solid #d6d6d6;
				border-radius: 0px;
				padding: 0 10px;
				color: #333;
				background: none;
				flex: 1;
				width: 100%;
				font-size: 16px;
				height: 64px;
			}
			input:focus {
				border: 0px solid #d6d6d6;
				border-radius: 0px;
				padding: 0 10px;
				color: #333;
				background: none;
				flex: 1;
				width: 100%;
				font-size: 16px;
				height: 64px;
			}
			.password-box {
				flex: 1;
				display: flex;
				width: 100%;
				position: relative;
				align-items: center;
				input {
					border: 0px solid #d6d6d6;
					border-radius: 0px;
					padding: 0 10px;
					color: #333;
					background: none;
					flex: 1;
					width: 100%;
					font-size: 16px;
					height: 64px;
				}
				input:focus {
					border: 0px solid #d6d6d6;
					border-radius: 0px;
					padding: 0 10px;
					color: #333;
					background: none;
					flex: 1;
					width: 100%;
					font-size: 16px;
					height: 64px;
				}
				.iconfont {
					cursor: pointer;
					z-index: 1;
					color: #000;
					top: 10px;
					font-size: 16px;
					line-height: 44px;
					position: absolute;
					right: 15px;
				}
			}
			input::placeholder {
				color: #666;
				font-size: 16px;
			}
			/deep/ .el-select {
				flex: 1;
				width: 100%;
			}
			/deep/ .el-select .el-input__inner {
				border: 0px solid #d6d6d6;
				border-radius: 0px;
				padding: 0 10px;
				color: #333;
				background: none;
				flex: 1;
				width: 100%;
				font-size: 16px;
				height: 64px;
			}
			/deep/ .el-select .is-focus .el-input__inner {
				border: 0px solid #d6d6d6;
				border-radius: 0px;
				padding: 0 10px;
				color: #333;
				background: none;
				flex: 1;
				width: 100%;
				font-size: 16px;
				height: 64px;
			}
			/deep/ .el-select .el-input__inner::placeholder{
				color: #666;
				font-size: 16px;
			}
		}
		.login-btn {
			border-radius: 0px;
			padding: 10px 0;
			margin: 10px 186px;
			background: none;
			display: flex;
			width: calc(100% - 372px);
			align-items: center;
			flex-wrap: wrap;
			.login-btn1 {
				width: 100%;
				order: 3;
			}
			.login-btn2 {
				width: auto;
				order: 2;
			}
			.login-btn3 {
				z-index: 1;
				top: 53%;
				flex: 1;
			}
			.loginInBt {
				border: 0;
				cursor: pointer;
				border-radius: 24px;
				padding: 0 24px;
				margin: 0 0 20px;
				outline: none;
				color: #fff;
				background: #446DFE;
				font-weight: bold;
				width: 100%;
				font-size: 16px;
				height: 47px;
			}
			.loginInBt:hover {
				opacity: 0.8;
			}
			.register {
				border: 0px solid #333;
				cursor: pointer;
				border-radius: 0px;
				padding: 0 10px;
				margin: 0 10px 15px 0;
				outline: none;
				color: #FFFFFF;
				background: none;
				width: auto;
				font-size: 16px;
				height: 36px;
			}
			.register:hover {
				opacity: 0.8;
			}
			.forget {
				border: 0;
				cursor: pointer;
				border-radius: 0px;
				padding: 0 10px;
				margin: 0 0 15px 5px;
				outline: none;
				color: #fff;
				background: none;
				width: auto;
				font-size: 15px;
				height: 36px;
			}
			.forget:hover {
				opacity: 0.8;
			}
		}
	}
	.idea-box1 {
		margin: 30px 0 0 0;
		color: #666;
		left: 34.5%;
		font-weight: 600;
		width: 200px;
		font-size: 32px;
		position: absolute;
		text-align: center;
		order: -1;
	}
}

</style>
