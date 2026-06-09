






















<template>
	<div class="addEdit-block">
		<el-form
			class="add-update-preview"
			ref="ruleForm"
			:model="ruleForm"
			:rules="rules"
			label-width="180px"
		>
			<template >
				<el-form-item class="input" v-if="type!='info'" label="维修编号" prop="weixiubianhao" >
					<el-input v-model="ruleForm.weixiubianhao" placeholder="维修编号" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-else-if="ruleForm.weixiubianhao" label="维修编号" prop="weixiubianhao" >
					<el-input v-model="ruleForm.weixiubianhao" placeholder="维修编号" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="资产编号" prop="zichanbianhao" >
					<el-input v-model="ruleForm.zichanbianhao" placeholder="资产编号" clearable  :readonly="ro.zichanbianhao"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="资产编号" prop="zichanbianhao" >
					<el-input v-model="ruleForm.zichanbianhao" placeholder="资产编号" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="资产名称" prop="zichanmingcheng" >
					<el-input v-model="ruleForm.zichanmingcheng" placeholder="资产名称" clearable  :readonly="ro.zichanmingcheng"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="资产名称" prop="zichanmingcheng" >
					<el-input v-model="ruleForm.zichanmingcheng" placeholder="资产名称" readonly></el-input>
				</el-form-item>
				<el-form-item class="select" v-if="type!='info'"  label="资产类别" prop="zichanleibie" >
					<el-select :disabled="ro.zichanleibie" v-model="ruleForm.zichanleibie" placeholder="请选择资产类别"  filterable>
						<el-option
							v-for="(item,index) in zichanleibieOptions"
							v-bind:key="index"
							:label="item"
							:value="item">
						</el-option>
					</el-select>
				</el-form-item>
				<el-form-item v-else class="input" label="资产类别" prop="zichanleibie" >
					<el-input v-model="ruleForm.zichanleibie"
						placeholder="资产类别" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="账号" prop="zhanghao" >
					<el-input v-model="ruleForm.zhanghao" placeholder="账号" clearable  :readonly="ro.zhanghao"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="账号" prop="zhanghao" >
					<el-input v-model="ruleForm.zhanghao" placeholder="账号" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="姓名" prop="xingming" >
					<el-input v-model="ruleForm.xingming" placeholder="姓名" clearable  :readonly="ro.xingming"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="姓名" prop="xingming" >
					<el-input v-model="ruleForm.xingming" placeholder="姓名" readonly></el-input>
				</el-form-item>
				<el-form-item class="date" v-if="type!='info'" label="维修时间" prop="weixiushijian" >
					<el-date-picker
						value-format="yyyy-MM-dd HH:mm:ss"
						v-model="ruleForm.weixiushijian" 
						type="datetime"
						:readonly="ro.weixiushijian"
						placeholder="维修时间"
					></el-date-picker>
				</el-form-item>
				<el-form-item class="input" v-else-if="ruleForm.weixiushijian" label="维修时间" prop="weixiushijian" >
					<el-input v-model="ruleForm.weixiushijian" placeholder="维修时间" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="维修费用" prop="weixiufeiyong" >
					<el-input v-model.number="ruleForm.weixiufeiyong" placeholder="维修费用" clearable  :readonly="ro.weixiufeiyong"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="维修费用" prop="weixiufeiyong" >
					<el-input v-model="ruleForm.weixiufeiyong" placeholder="维修费用" readonly></el-input>
				</el-form-item>
			</template>
			<el-form-item class="textarea" v-if="type!='info'" label="情况说明" prop="qingkuangshuoming" >
				<el-input
					style="min-width: 200px; max-width: 600px;"
					type="textarea"
					:rows="8"
					placeholder="情况说明"
					v-model="ruleForm.qingkuangshuoming" >
				</el-input>
			</el-form-item>
			<el-form-item v-else-if="ruleForm.qingkuangshuoming" label="情况说明" prop="qingkuangshuoming"  class="textBox">
				<span class="text">{{ruleForm.qingkuangshuoming}}</span>
			</el-form-item>
			<el-form-item class="textarea" v-if="type!='info'" label="维修记录" prop="weixiujilu" >
				<el-input
					style="min-width: 200px; max-width: 600px;"
					type="textarea"
					:rows="8"
					placeholder="维修记录"
					v-model="ruleForm.weixiujilu" >
				</el-input>
			</el-form-item>
			<el-form-item v-else-if="ruleForm.weixiujilu" label="维修记录" prop="weixiujilu"  class="textBox">
				<span class="text">{{ruleForm.weixiujilu}}</span>
			</el-form-item>
			<el-form-item class="textarea" v-if="type!='info'" label="维护建议" prop="weihujianyi" >
				<el-input
					style="min-width: 200px; max-width: 600px;"
					type="textarea"
					:rows="8"
					placeholder="维护建议"
					v-model="ruleForm.weihujianyi" >
				</el-input>
				<el-button class="viewBtn" type="text" size="small" @click="AILongClick('weihujianyi', '维护建议', '0')"> AI生成</el-button>
			</el-form-item>
			<el-form-item v-else-if="ruleForm.weihujianyi" label="维护建议" prop="weihujianyi"  class="textBox">
				<span class="text">{{ruleForm.weihujianyi}}</span>
			</el-form-item>
			<el-form-item class="btn">
				<el-button class="btn3"  v-if="type!='info'" type="success" @click="onSubmit">
					<span class="icon iconfont icon-queren15"></span>
					提交
				</el-button>
				<el-button class="btn4" v-if="type!='info'" type="success" @click="back()">
					<span class="icon iconfont icon-guanbi2"></span>
					取消
				</el-button>
				<el-button class="btn5" v-if="type=='info'" type="success" @click="back()">
					<span class="icon iconfont icon-fanhui13"></span>
					返回
				</el-button>
			</el-form-item>
		</el-form>
    

	</div>
</template>
<script>
	import { 
		isIntNumer,
	} from "@/utils/validate";
	export default {
		data() {
			var validateIntNumber = (rule, value, callback) => {
				if(!value){
					callback();
				} else if (!isIntNumer(value)) {
					callback(new Error("请输入整数"));
				} else {
					callback();
				}
			};
			return {
				id: '',
				type: '',
			
			
				ro:{
					weixiubianhao : false,
					zichanbianhao : false,
					zichanmingcheng : false,
					zichanleibie : false,
					zhanghao : false,
					xingming : false,
					weixiushijian : false,
					qingkuangshuoming : false,
					weixiufeiyong : false,
					weixiujilu : false,
					weihujianyi : false,
				},
			
				ruleForm: {
					weixiubianhao: this.getUUID(),
					zichanbianhao: '',
					zichanmingcheng: '',
					zichanleibie: '',
					zhanghao: '',
					xingming: '',
					weixiushijian: '',
					qingkuangshuoming: '',
					weixiufeiyong: '',
					weixiujilu: '',
					weihujianyi: '',
				},
				zichanleibieOptions: [],

				rules: {
					weixiubianhao: [
					],
					zichanbianhao: [
					],
					zichanmingcheng: [
					],
					zichanleibie: [
					],
					zhanghao: [
					],
					xingming: [
					],
					weixiushijian: [
					],
					qingkuangshuoming: [
					],
					weixiufeiyong: [
						{ validator: validateIntNumber, trigger: 'blur' },
					],
					weixiujilu: [
					],
					weihujianyi: [
					],
				},
			};
		},
		props: ["parent"],
		computed: {
			sessionForm() {
				return JSON.parse(this.$storage.getObj('userForm'))
			},
			sessionTable() {
				return this.$storage.get('sessionTable')
			},



		},
		components: {
		},
		created() {
			this.ruleForm.weixiushijian = this.getCurDateTime()
		},
		methods: {
			imgPreView(url){
				this.$parent.imgPreView(url)
			},
			// 下载
			download(file){
				window.open(`${file}`)
			},
			// 初始化
			init(id,type ) {
				if (id) {
					this.id = id;
					this.type = type;
				}
				if(this.type=='info'||this.type=='else'||this.type=='msg'){
					this.info(id);
				}else if(this.type=='logistics'){
					for(let x in this.ro) {
						this.ro[x] = true
					}
					this.logistics=false;
					this.info(id);
				}else if(this.type=='cross'){
					var obj = this.$storage.getObj('crossObj');
					for (var o in obj){
						if(o=='weixiubianhao'){
							this.ruleForm.weixiubianhao = obj[o];
							this.ro.weixiubianhao = true;
							continue;
						}
						if(o=='zichanbianhao'){
							this.ruleForm.zichanbianhao = obj[o];
							this.ro.zichanbianhao = true;
							continue;
						}
						if(o=='zichanmingcheng'){
							this.ruleForm.zichanmingcheng = obj[o];
							this.ro.zichanmingcheng = true;
							continue;
						}
						if(o=='zichanleibie'){
							this.ruleForm.zichanleibie = obj[o];
							this.ro.zichanleibie = true;
							continue;
						}
						if(o=='zhanghao'){
							this.ruleForm.zhanghao = obj[o];
							this.ro.zhanghao = true;
							continue;
						}
						if(o=='xingming'){
							this.ruleForm.xingming = obj[o];
							this.ro.xingming = true;
							continue;
						}
						if(o=='weixiushijian'){
							this.ruleForm.weixiushijian = obj[o];
							this.ro.weixiushijian = true;
							continue;
						}
						if(o=='qingkuangshuoming'){
							this.ruleForm.qingkuangshuoming = obj[o];
							this.ro.qingkuangshuoming = true;
							continue;
						}
						if(o=='weixiufeiyong'){
							this.ruleForm.weixiufeiyong = obj[o];
							this.ro.weixiufeiyong = true;
							continue;
						}
						if(o=='weixiujilu'){
							this.ruleForm.weixiujilu = obj[o];
							this.ro.weixiujilu = true;
							continue;
						}
						if(o=='weihujianyi'){
							this.ruleForm.weihujianyi = obj[o];
							this.ro.weihujianyi = true;
							continue;
						}
					}
				}

				// 获取用户信息
				this.$http({
					url: `${this.sessionTable}/session`,
					method: "get"
				}).then(({ data }) => {
					if (data && data.code === 0) {
						var json = data.data;
						if(((json.zhanghao!=''&&json.zhanghao) || json.zhanghao==0) && this.sessionTable!="users"){
							this.ruleForm.zhanghao = json.zhanghao
							this.ro.zhanghao = true;
						}
						if(((json.xingming!=''&&json.xingming) || json.xingming==0) && this.sessionTable!="users"){
							this.ruleForm.xingming = json.xingming
							this.ro.xingming = true;
						}
					} else {
						this.$message.error(data.msg);
					}
				});
				this.$http({
					url: `option/zichanleibie/zichanleibie`,
					method: "get",
				}).then(({ data }) => {
					if (data && data.code === 0) {
						this.zichanleibieOptions = data.data;
					} else {
						this.$message.error(data.msg);
					}
				});
			
			},
			// 多级联动参数

			async info(id) {
				await this.$http({
					url: `weixiujilu/info/${id}`,
					method: "get"
				}).then(({ data }) => {
					if (data && data.code === 0) {
						this.ruleForm = data.data;
						//解决前台上传图片后台不显示的问题
						let reg=new RegExp('../../../upload','g')//g代表全部
					} else {
						this.$message.error(data.msg);
					}
				});
			},

			// 提交
			async onSubmit() {
					if(this.ruleForm.weixiubianhao) {
						this.ruleForm.weixiubianhao = String(this.ruleForm.weixiubianhao)
					}
					var objcross = this.$storage.getObj('crossObj');
					if(!this.ruleForm.id) {
						delete this.ruleForm.userid
					}
					await this.$refs["ruleForm"].validate(async valid => {
						if (valid) {
							if(this.type=='cross'){
								var statusColumnName = this.$storage.get('statusColumnName');
								var statusColumnValue = this.$storage.get('statusColumnValue');
								if(statusColumnName!='') {
									var obj = this.$storage.getObj('crossObj');
									if(statusColumnName && !statusColumnName.startsWith("[")) {
										var notUpdateColumn = 'zichanzhuangtai'.split(',')
										if(changeInList(statusColumnName,notUpdateColumn)) {
											for (var o in obj){
												if(o==statusColumnName){
													obj[o] = statusColumnValue;
												}
											}
											var table = this.$storage.get('crossTable');
											await this.$http({
												url: `${table}/update`,
												method: "post",
												data: obj
											}).then(({ data }) => {});
										}
										function changeInList(name,arr){
											for(let x in arr) {
												if(arr[x] == name) {
													return false
												}
											}
											return true
										}
									}
								}
							}
							let changeType = true
							let errMsg = ''
							if(this.type=='cross') {
								await this.$http.post('updateColumn/zichanxinxi/1',{
									csuUpdateColumn: 'zichanzhuangtai',
									csuUpdateColumnValue: '闲置',
									csuConditionColumn: 'zichanbianhao',
									csuConditionColumnValue: this.ruleForm.zichanbianhao
								}).then(rs=>{
									if(rs.data.code!=0) {
										changeType = false
										errMsg = '已维修'
									}
								},err=>{
									changeType = false
									errMsg = '已维修'
								})
								if(!changeType) {
									this.$message.error(errMsg);
									return false
								}
							}
							await this.$http({
								url: `weixiujilu/${!this.ruleForm.id ? "save" : "update"}`,
								method: "post",
								data: this.ruleForm
							}).then(async ({ data }) => {
								if (data && data.code === 0) {
									this.$message({
										message: "操作成功",
										type: "success",
										duration: 1500,
										onClose: () => {
											this.parent.showFlag = true;
											this.parent.addOrUpdateFlag = false;
											this.parent.weixiujiluCrossAddOrUpdateFlag = false;
											this.parent.search();
										}
									});
								} else {
									this.$message.error(data.msg);
								}
							});
						}
					});
			},
			// 获取uuid
			getUUID () {
				return new Date().getTime();
			},
			// 返回
			back() {
				this.parent.showFlag = true;
				this.parent.addOrUpdateFlag = false;
				this.parent.weixiujiluCrossAddOrUpdateFlag = false;
			},
			AILongClick(e, name, colLength) {
				let text = ''
				if(this.ruleForm.zichanmingcheng) {
					text += ('资产名称 ' + this.ruleForm.zichanmingcheng + '，')
				}
				if(this.ruleForm.zichanleibie) {
					text += ('资产类别 ' + this.ruleForm.zichanleibie + '，')
				}
				if(this.ruleForm.qingkuangshuoming) {
					text += ('情况说明 ' + this.ruleForm.qingkuangshuoming + '，')
				}
				if(this.ruleForm.weixiufeiyong) {
					text += ('维修费用 ' + this.ruleForm.weixiufeiyong + '，')
				}
				if(this.ruleForm.weixiujilu) {
					text += ('维修记录 ' + this.ruleForm.weixiujilu + '，')
				}
				text += ('的' + name + '，' + '控制在' + colLength + '字内')
				let loading = null
				loading = this.$loading({
					lock: true,
					text: '正在生成...',
					spinner: 'el-icon-loading',
					background: 'rgba(0, 0, 0, 0.7)'
				});
				this.$http.post('deepseek/askai',{ask: text}).then(res=>{
					if (res.data.code == 0) {
						if (loading) loading.close()
						this.ruleForm[e] = this.removeSymbols(res.data.data)
						this.$forceUpdate()
					}else {
						if (loading) loading.close()
					}
				},err=>{
					if (loading) loading.close()
				})
			},
			removeSymbols(str) {
				return str.replace(/[*\n]/g, '');
			},
		}
	};
</script>
<style lang="scss" scoped>
	.addEdit-block {
		border-radius: 8px;
		padding: 25px 30px;
		margin: 30px 30px 0 0;
		background: #FFFFFF;
	}
	.add-update-preview {
		border: 0px solid #ddd;
		border-radius: 10px;
		padding: 30px;
		box-shadow: none;
		background: #ffffff;
		display: flex;
		flex-wrap: wrap;
	}
	.amap-wrapper {
		width: 100%;
		height: 500px;
	}
	
	.search-box {
		position: absolute;
	}
	
	.el-date-editor.el-input {
		width: auto;
	}
	.add-update-preview /deep/ .el-form-item {
		margin: 0 20px 20px;
		display: flex;
		width: calc(33.33% - 40px);
		align-items: center;
	}
	.add-update-preview .el-form-item /deep/ .el-form-item__label {
		padding: 0 10px;
		color: #333333;
		white-space: nowrap;
		font-weight: 500;
		width: 180px;
		font-size: 18px;
		line-height: 64px;
		text-align: left;
	}
	
	.add-update-preview .el-form-item /deep/ .el-form-item__content {
		margin-left: auto !important;
		margin: auto !important;
		display: flex;
		width: 100%;
		justify-content: flex-start;
		align-items: flex-start;
		flex-wrap: wrap;
	}
	.add-update-preview /deep/ .el-form-item.editorBox {
		margin: 0 20px 20px;
		display: flex;
		width: 100%;
	}
	.add-update-preview .el-form-item.editorBox /deep/ .el-form-item__label {
		padding: 0 10px;
		color: #333333;
		white-space: nowrap;
		font-weight: 500;
		width: 180px;
		font-size: 18px;
		line-height: 64px;
		text-align: left;
	}
	
	.add-update-preview .el-form-item.editorBox /deep/ .el-form-item__content {
		margin-left: auto !important;
		padding: 0 10px;
		margin: auto !important;
		display: flex;
		width: 100%;
		justify-content: flex-start;
		align-items: flex-start;
		flex-wrap: wrap;
	}
	.add-update-preview /deep/.el-form-item.editorBox .editor {
		box-shadow: inset 0px 10px 6px 1px #F3F3F3;
		max-width: 100% !important;
		background: #fff;
		display: flex;
		width: 100%;
		align-items: flex-start;
		flex-wrap: wrap;
		height: auto;
	}
	.add-update-preview /deep/.el-form-item.editorBox .editor .ql-toolbar {
		border: 1px solid #eee;
		background: none;
		width: 100%;
		border-width: 1px 1px 0;
	}
	.add-update-preview /deep/.el-form-item.editorBox .editor .ql-container {
		border: 1px solid #eee;
		background: none;
		width: 100%;
		min-height: 200px;
	}
	.add-update-preview /deep/.el-form-item.editorBox .editor .ql-container .ql-blank::before {
		color: #666;
		font-size: 16px;
	}
	
	.add-update-preview /deep/ .el-form-item.textBox {
		margin: 0 20px 20px;
		display: flex;
		width: calc(33.33% - 40px);
	}
	.add-update-preview .el-form-item.textBox /deep/ .el-form-item__label {
		padding: 0 10px;
		color: #333333;
		white-space: nowrap;
		font-weight: 500;
		width: 180px;
		font-size: 18px;
		line-height: 64px;
		text-align: left;
	}
	
	.add-update-preview .el-form-item.textBox /deep/ .el-form-item__content {
		margin-left: auto !important;
		padding: 0 10px;
		margin: auto !important;
		display: flex;
		width: 100%;
		justify-content: flex-start;
		align-items: flex-start;
		flex-wrap: wrap;
	}
	.add-update-preview /deep/.el-form-item.textBox span.text {
		border: 1px solid #DADFE;
		border-radius: 4px;
		padding: 12px;
		box-shadow: inset 0px 3px 6px 1px rgba(0,0,0,0.16);
		outline: none;
		color: #666;
		background: #fff;
		width: 100%;
		font-size: 18px;
		height: auto;
	}
	
	.add-update-preview .el-input {
		width: 100%;
	}
	.add-update-preview .el-input /deep/ .el-input__inner {
		border-radius: 4px;
		padding: 0 12px;
		box-shadow: inset 0px 3px 6px 1px rgba(0,0,0,0.16);
		outline: none;
		color: #333;
		background: #FFFFFF;
		width: 100%;
		font-size: 18px;
		border-color: #e8e9eb;
		border-width: 1px;
		border-style: solid;
		height: 64px;
	}
	.add-update-preview .el-input /deep/ .el-input__inner[readonly="readonly"] {
		border-radius: 4px;
		padding: 0 12px;
		box-shadow: inset 0px 3px 6px 1px rgba(0,0,0,0.16);
		outline: none;
		color: #333;
		background: #FFFFFF;
		width: 100%;
		font-size: 18px;
		border-color: #e8e9eb;
		border-width: 1px;
		border-style: solid;
		height: 64px;
	}
	.add-update-preview .el-input-number {
		text-align: left;
		width: 100%;
	}
	.add-update-preview .el-input-number /deep/ .el-input__inner {
		text-align: left;
		border-radius: 4px;
		padding: 0 12px;
		box-shadow: inset 0px 3px 6px 1px rgba(0,0,0,0.16);
		outline: none;
		color: #333;
		background: #FFFFFF;
		width: 100%;
		font-size: 18px;
		border-color: #e8e9eb;
		border-width: 1px;
		border-style: solid;
		height: 64px;
	}
	.add-update-preview .el-input-number /deep/ .is-disabled .el-input__inner {
		text-align: left;
		border-radius: 4px;
		padding: 0 12px;
		box-shadow: inset 0px 3px 6px 1px rgba(0,0,0,0.16);
		outline: none;
		color: #333;
		background: #FFFFFF;
		width: 100%;
		font-size: 18px;
		border-color: #e8e9eb;
		border-width: 1px;
		border-style: solid;
		height: 64px;
	}
	.add-update-preview .el-input-number /deep/ .el-input-number__decrease {
		display: none;
	}
	.add-update-preview .el-input-number /deep/ .el-input-number__increase {
		display: none;
	}
	.add-update-preview .el-select {
		width: 100%;
	}
	.add-update-preview .el-select /deep/ .el-input__inner {
		border-radius: 4px;
		padding: 0 12px;
		box-shadow: inset 0px 3px 6px 1px rgba(0,0,0,0.16);
		outline: none;
		color: #333;
		background: #FFFFFF;
		width: 100%;
		font-size: 18px;
		border-color: #e8e9eb;
		border-width: 1px;
		border-style: solid;
		height: 64px;
	}
	.add-update-preview .el-select /deep/ .is-disabled .el-input__inner {
		border-radius: 4px;
		padding: 0 12px;
		box-shadow: inset 0px 3px 6px 1px rgba(0,0,0,0.16);
		outline: none;
		color: #333;
		background: #FFFFFF;
		width: 100%;
		font-size: 18px;
		border-color: #e8e9eb;
		border-width: 1px;
		border-style: solid;
		height: 64px;
	}
	.add-update-preview .el-date-editor {
		width: 100%;
	}
	.add-update-preview .el-date-editor /deep/ .el-input__inner {
		border-radius: 4px;
		padding: 0 30px;
		box-shadow: inset 0px 3px 6px 1px rgba(0,0,0,0.16);
		outline: none;
		color: #333;
		background: #FFFFFF;
		width: 100%;
		font-size: 18px;
		border-color: #e8e9eb;
		border-width: 1px;
		border-style: solid;
		height: 64px;
	}
	.add-update-preview .el-date-editor /deep/ .el-input__inner[readonly="readonly"] {
		border-radius: 4px;
		padding: 0 30px;
		box-shadow: inset 0px 3px 6px 1px rgba(0,0,0,0.16);
		outline: none;
		color: #333;
		background: #FFFFFF;
		width: 100%;
		font-size: 18px;
		border-color: #e8e9eb;
		border-width: 1px;
		border-style: solid;
		height: 64px;
	}
	.add-update-preview .viewBtn {
		border: 1px solid #206cb4;
		cursor: pointer;
		border-radius: 8px;
		padding: 0 15px;
		margin: 0 20px 0 0;
		outline: none;
		color: #FFFFFF;
		background: #446DFE;
		width: 100%;
		font-size: 18px;
		line-height: 40px;
		height: 64px;
		.iconfont {
			margin: 0 2px;
			color: #fff;
			display: none;
			font-size: 14px;
			height: 40px;
		}
	}
	.add-update-preview .viewBtn:hover {
		opacity: 0.8;
	}
	.add-update-preview .downBtn {
		border: 1px solid #206cb4;
		cursor: pointer;
		border-radius: 8px;
		padding: 0 15px;
		margin: 0 20px 0 0;
		outline: none;
		color: #FFFFFF;
		background: #446DFE;
		width: 100%;
		font-size: 18px;
		line-height: 40px;
		height: 64px;
		.iconfont {
			margin: 0 2px;
			color: #fff;
			display: none;
			font-size: 14px;
			height: 40px;
		}
	}
	.add-update-preview .downBtn:hover {
		opacity: 0.8;
	}
	.add-update-preview .unBtn {
		border: 1px solid #206cb4;
		cursor: pointer;
		border-radius: 8px;
		padding: 0 15px;
		margin: 0 20px 0 0;
		outline: none;
		color: #FFFFFF;
		background: #446DFE;
		width: 100%;
		font-size: 18px;
		line-height: 40px;
		height: 64px;
		.iconfont {
			margin: 0 2px;
			color: #fff;
			display: none;
			font-size: 14px;
			height: 40px;
		}
	}
	.add-update-preview .unBtn:hover {
		opacity: 0.8;
	}
	.add-update-preview /deep/ .el-upload--picture-card {
		background: transparent;
		border: 0;
		border-radius: 0;
		width: auto;
		height: auto;
		line-height: initial;
		vertical-align: middle;
	}
	
	.add-update-preview /deep/ .upload .upload-img {
		border: 1px solid #e8e9eb;
		cursor: pointer;
		border-radius: 4px;
		box-shadow: inset 0px 3px 6px 1px rgba(0,0,0,0.16);
		color: #999;
		background: #fff;
		font-weight: 600;
		width: 80px;
		font-size: 30px;
		line-height: 80px;
		text-align: center;
		height: auto;
	}
	
	.add-update-preview /deep/ .el-upload-list .el-upload-list__item {
		border: 1px solid #e8e9eb;
		cursor: pointer;
		border-radius: 4px;
		box-shadow: inset 0px 3px 6px 1px rgba(0,0,0,0.16);
		color: #999;
		background: #fff;
		font-weight: 600;
		width: 80px;
		font-size: 30px;
		line-height: 80px;
		text-align: center;
		height: auto;
	}
	
	.add-update-preview /deep/ .el-upload .el-icon-plus {
		border: 1px solid #e8e9eb;
		cursor: pointer;
		border-radius: 4px;
		box-shadow: inset 0px 3px 6px 1px rgba(0,0,0,0.16);
		color: #999;
		background: #fff;
		font-weight: 600;
		width: 80px;
		font-size: 30px;
		line-height: 80px;
		text-align: center;
		height: auto;
	}
	.add-update-preview /deep/ .el-upload__tip {
		padding: 0 10px;
		color: #333333;
		font-size: 15px;
	}
	.add-update-preview /deep/ .el-form-item.fileupload {
		margin: 0 20px 20px;
		display: flex;
		width: calc(33.33% - 40px);
	}
	.add-update-preview .el-form-item.fileupload /deep/ .el-form-item__label {
		padding: 0 10px;
		color: #333333;
		white-space: nowrap;
		font-weight: 500;
		width: 180px;
		font-size: 18px;
		line-height: 40px;
		text-align: left;
	}
	
	.add-update-preview .el-form-item.fileupload /deep/ .el-form-item__content {
		margin-left: auto !important;
		margin: auto !important;
		display: flex;
		width: 100%;
		justify-content: flex-start;
		align-items: flex-start;
		flex-wrap: wrap;
	}
	.add-update-preview .el-form-item.fileupload /deep/ .el-upload-dragger {
		border: 0;
		cursor: pointer;
		background-color: #fff;
		border-radius: 4px;
		padding: 5px 40px 20px;
		box-shadow: inset 0px 3px 6px 1px rgba(0,0,0,0.16);
		overflow: hidden;
		width: auto;
		box-sizing: border-box;
		text-align: center;
		height: auto;
	}
	.add-update-preview .el-form-item.fileupload .el-upload-dragger /deep/ .el-icon-upload {
		margin: 0;
		color: #206cb480;
		font-size: 66px;
		line-height: 1;
	}
	.add-update-preview .el-form-item.fileupload .el-upload-dragger /deep/ .el-upload__text {
		color: #606266;
		textalign: center;
		fontsize: 14px;
		line-height: 1;
	}
	.add-update-preview .el-form-item.fileupload .el-upload-dragger /deep/ .el-upload__text em {
		fontstyle: normal;
		color: #409EFF;
	}
	
	.add-update-preview .el-textarea /deep/ .el-textarea__inner {
		border: 1px solid #DADFE;
		border-radius: 4px;
		padding: 12px;
		box-shadow: inset 0px 3px 6px 1px rgba(0,0,0,0.16);
		outline: none;
		color: #666;
		background: #fff;
		width: 100%;
		font-size: 16px;
		height: auto;
	}
	.add-update-preview .el-textarea /deep/ .el-textarea__inner[readonly="readonly"] {
		border: 1px solid #DADFE;
		border-radius: 4px;
		padding: 12px;
		box-shadow: inset 0px 3px 6px 1px rgba(0,0,0,0.16);
		outline: none;
		color: #666;
		background: #fff;
		width: 100%;
		font-size: 16px;
		height: auto;
	}
	.add-update-preview /deep/ .el-form-item.btn {
		padding: 0 30px;
		margin: 20px auto 0;
		display: flex;
		width: 100%;
		justify-content: center;
		.btn1 {
			border: 1px solid #206cb4;
			cursor: pointer;
			padding: 0 24px;
			margin: 4px auto;
			color: #FFFFFF;
			font-weight: bold;
			font-size: 16px;
			line-height: 47px;
			border-radius: 24px;
			outline: none;
			background: #446DFE;
			width: auto;
			min-width: 176px;
			height: 47px;
			.iconfont {
				margin: 0 2px;
				color: #fff;
				display: none;
				font-size: 16px;
				height: 40px;
			}
		}
		.btn1:hover {
			opacity: 0.8;
		}
		.btn2 {
			border: 0px solid #397cf9;
			cursor: pointer;
			padding: 0 24px;
			margin: 4px auto;
			color: #000000;
			font-weight: bold;
			font-size: 16px;
			border-radius: 24px;
			outline: none;
			background: #F2F1F1;
			width: auto;
			min-width: 176px;
			height: 47px;
			.iconfont {
				margin: 0 2px;
				color: #fff;
				display: none;
				font-size: 16px;
				height: 40px;
			}
		}
		.btn2:hover {
			opacity: 0.8;
		}
		.btn3 {
			border: 1px solid #206cb4;
			cursor: pointer;
			padding: 0 24px;
			margin: 4px auto;
			color: #FFFFFF;
			font-weight: bold;
			font-size: 16px;
			line-height: 47px;
			border-radius: 24px;
			outline: none;
			background: #446DFE;
			width: auto;
			min-width: 176px;
			height: 47px;
			.iconfont {
				margin: 0 2px;
				color: #fff;
				display: none;
				font-size: 16px;
				height: 40px;
			}
		}
		.btn3:hover {
			opacity: 0.8;
		}
		.btn4 {
			border: 0px solid #397cf9;
			cursor: pointer;
			padding: 0 24px;
			margin: 4px auto;
			color: #000000;
			font-weight: bold;
			font-size: 16px;
			border-radius: 24px;
			outline: none;
			background: #F2F1F1;
			width: auto;
			min-width: 176px;
			height: 47px;
			.iconfont {
				margin: 0 2px;
				color: #fff;
				display: none;
				font-size: 16px;
				height: 40px;
			}
		}
		.btn4:hover {
			opacity: 0.8;
		}
		.btn5 {
			border: 0px solid #397cf9;
			cursor: pointer;
			padding: 0 24px;
			margin: 4px auto;
			color: #000000;
			font-weight: bold;
			font-size: 16px;
			border-radius: 24px;
			outline: none;
			background: #F2F1F1;
			width: auto;
			min-width: 176px;
			height: 47px;
			.iconfont {
				margin: 0 2px;
				color: #fff;
				display: none;
				font-size: 16px;
				height: 40px;
			}
		}
		.btn5:hover {
			opacity: 0.8;
		}
	}
	.add-update-preview .el-form-item.btn /deep/ .el-form-item__label {
		padding: 0 10px;
		color: #333333;
		white-space: nowrap;
		font-weight: 500;
		width: 180px;
		font-size: 18px;
		line-height: 64px;
		text-align: left;
	}
	
	.add-update-preview .el-form-item.btn /deep/ .el-form-item__content {
	}
</style>
