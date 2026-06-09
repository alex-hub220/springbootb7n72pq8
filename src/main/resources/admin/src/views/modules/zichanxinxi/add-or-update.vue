
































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
				<el-form-item class="upload" v-if="type!='info' && !ro.fengmian" label="封面" prop="fengmian" >
					<file-upload
						tip="点击上传封面"
						action="file/upload"
						:limit="3"
						:disabled="ro.fengmian"
						:multiple="true"
						:fileUrls="ruleForm.fengmian?ruleForm.fengmian:''"
						@change="fengmianUploadChange"
					></file-upload>
				</el-form-item>
				<el-form-item class="upload" v-else-if="ruleForm.fengmian" label="封面" prop="fengmian" >
					<img v-if="ruleForm.fengmian.substring(0,4)=='http'&&ruleForm.fengmian.split(',w').length>1" class="upload-img" style="margin-right:20px;" v-bind:key="index" :src="ruleForm.fengmian" width="100" height="100" @click="imgPreView(ruleForm.tupian)">
					<img v-else-if="ruleForm.fengmian.substring(0,4)=='http'" class="upload-img" style="margin-right:20px;" v-bind:key="index" :src="ruleForm.fengmian.split(',')[0]" width="100" height="100" @click="imgPreView(ruleForm.tupian.split(',')[0])">
					<img v-else class="upload-img" style="margin-right:20px;" v-bind:key="index" v-for="(item,index) in ruleForm.fengmian.split(',')" :src="$base.url+item" width="100" height="100" @click="imgPreView($base.url+item)">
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
				<el-form-item class="input" v-if="type!='info'"  label="规格型号" prop="guigexinghao" >
					<el-input v-model="ruleForm.guigexinghao" placeholder="规格型号" clearable  :readonly="ro.guigexinghao"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="规格型号" prop="guigexinghao" >
					<el-input v-model="ruleForm.guigexinghao" placeholder="规格型号" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="采购金额" prop="caigoujine" >
					<el-input-number v-model="ruleForm.caigoujine" placeholder="采购金额" :disabled="ro.caigoujine"></el-input-number>
				</el-form-item>
				<el-form-item v-else class="input" label="采购金额" prop="caigoujine" >
					<el-input v-model="ruleForm.caigoujine" placeholder="采购金额" readonly></el-input>
				</el-form-item>
				<el-form-item class="date" v-if="type!='info'" label="采购日期" prop="caigouriqi" >
					<el-date-picker
						format="yyyy 年 MM 月 dd 日"
						value-format="yyyy-MM-dd"
						v-model="ruleForm.caigouriqi" 
						type="date"
						:readonly="ro.caigouriqi"
						placeholder="采购日期"
					></el-date-picker> 
				</el-form-item>
				<el-form-item class="input" v-else-if="ruleForm.caigouriqi" label="采购日期" prop="caigouriqi" >
					<el-input v-model="ruleForm.caigouriqi" placeholder="采购日期" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="使用年限" prop="shiyongnianxian" >
					<el-input v-model="ruleForm.shiyongnianxian" placeholder="使用年限" clearable  :readonly="ro.shiyongnianxian"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="使用年限" prop="shiyongnianxian" >
					<el-input v-model="ruleForm.shiyongnianxian" placeholder="使用年限" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="资产数量" prop="zichanshuliang" >
					<el-input v-model.number="ruleForm.zichanshuliang" placeholder="资产数量" clearable  :readonly="ro.zichanshuliang"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="资产数量" prop="zichanshuliang" >
					<el-input v-model="ruleForm.zichanshuliang" placeholder="资产数量" readonly></el-input>
				</el-form-item>
				<el-form-item class="select" v-if="type!='info'"  label="资产状态" prop="zichanzhuangtai" >
					<el-select :disabled="ro.zichanzhuangtai" v-model="ruleForm.zichanzhuangtai" placeholder="请选择资产状态"  filterable>
						<el-option
							v-for="(item,index) in zichanzhuangtaiOptions"
							v-bind:key="index"
							:label="item"
							:value="item">
						</el-option>
					</el-select>
				</el-form-item>
				<el-form-item v-else class="input" label="资产状态" prop="zichanzhuangtai" >
					<el-input v-model="ruleForm.zichanzhuangtai"
						placeholder="资产状态" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="存放地点" prop="cunfangdidian" >
					<el-input v-model="ruleForm.cunfangdidian" placeholder="存放地点" clearable  :readonly="ro.cunfangdidian"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="存放地点" prop="cunfangdidian" >
					<el-input v-model="ruleForm.cunfangdidian" placeholder="存放地点" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="资产净值" prop="zichanjingzhi" >
					<el-input v-model="ruleForm.zichanjingzhi" placeholder="资产净值" clearable  :readonly="ro.zichanjingzhi"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="资产净值" prop="zichanjingzhi" >
					<el-input v-model="ruleForm.zichanjingzhi" placeholder="资产净值" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="维修次数" prop="weixiucishu" >
					<el-input v-model.number="ruleForm.weixiucishu" placeholder="维修次数" clearable  :readonly="ro.weixiucishu"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="维修次数" prop="weixiucishu" >
					<el-input v-model="ruleForm.weixiucishu" placeholder="维修次数" readonly></el-input>
				</el-form-item>
				<el-form-item class="date" v-if="type!='info'" label="上次维修日期" prop="shangciweixiuriqi" >
					<el-date-picker
						format="yyyy 年 MM 月 dd 日"
						value-format="yyyy-MM-dd"
						v-model="ruleForm.shangciweixiuriqi" 
						type="date"
						:readonly="ro.shangciweixiuriqi"
						placeholder="上次维修日期"
					></el-date-picker> 
				</el-form-item>
				<el-form-item class="input" v-else-if="ruleForm.shangciweixiuriqi" label="上次维修日期" prop="shangciweixiuriqi" >
					<el-input v-model="ruleForm.shangciweixiuriqi" placeholder="上次维修日期" readonly></el-input>
				</el-form-item>
				<el-form-item class="fileupload" v-if="type!='info'&& !ro.xiangguanwendang" label="相关文档" prop="xiangguanwendang" >
					<file-upload
						tip="点击上传相关文档"
						action="file/upload"
						:limit="1"
						:type="2"
						:multiple="true"
						:disabled="ro.xiangguanwendang"
						:fileUrls="ruleForm.xiangguanwendang?ruleForm.xiangguanwendang:''"
						@change="xiangguanwendangUploadChange"
					></file-upload>
				</el-form-item>  
				<el-form-item v-else-if="ruleForm.xiangguanwendang" label="相关文档" prop="xiangguanwendang" >
					<el-button class="downBtn" type="text" size="small" @click="download($base.url+ruleForm.xiangguanwendang)">
						<span class="icon iconfont icon-xiazai7"></span>
						下载
					</el-button>
				</el-form-item>
				<el-form-item v-else-if="!ruleForm.xiangguanwendang" label="相关文档" prop="xiangguanwendang" >
					<el-button class="unBtn" type="text" size="small">
						<span class="icon iconfont icon-jubao"></span>
						暂无
					</el-button>
				</el-form-item>
			</template>
			<el-form-item class="textarea" v-if="type!='info'" label="档案记录" prop="danganjilu" >
				<el-input
					style="min-width: 200px; max-width: 600px;"
					type="textarea"
					:rows="8"
					placeholder="档案记录"
					v-model="ruleForm.danganjilu" >
				</el-input>
				<el-button class="viewBtn" type="text" size="small" @click="AILongClick('danganjilu', '档案记录', '0')"> AI生成</el-button>
			</el-form-item>
			<el-form-item v-else-if="ruleForm.danganjilu" label="档案记录" prop="danganjilu"  class="textBox">
				<span class="text">{{ruleForm.danganjilu}}</span>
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
		isNumber,
		isIntNumer,
	} from "@/utils/validate";
	export default {
		data() {
			var validateNumber = (rule, value, callback) => {
				if(!value){
					callback();
				} else if (!isNumber(value)) {
					callback(new Error("请输入数字"));
				} else {
					callback();
				}
			};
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
					zichanbianhao : false,
					zichanmingcheng : false,
					fengmian : false,
					zichanleibie : false,
					guigexinghao : false,
					caigoujine : false,
					caigouriqi : false,
					shiyongnianxian : false,
					zichanshuliang : false,
					zichanzhuangtai : false,
					cunfangdidian : false,
					zichanjingzhi : false,
					weixiucishu : false,
					shangciweixiuriqi : false,
					xiangguanwendang : false,
					danganjilu : false,
				},
			
				ruleForm: {
					zichanbianhao: '',
					zichanmingcheng: '',
					fengmian: '',
					zichanleibie: '',
					guigexinghao: '',
					caigoujine: '',
					caigouriqi: '',
					shiyongnianxian: '',
					zichanshuliang: '',
					zichanzhuangtai: '',
					cunfangdidian: '',
					zichanjingzhi: '',
					weixiucishu: '',
					shangciweixiuriqi: '',
					xiangguanwendang: '',
					danganjilu: '',
				},
				zichanleibieOptions: [],
				zichanzhuangtaiOptions: [],

				rules: {
					zichanbianhao: [
					],
					zichanmingcheng: [
					],
					fengmian: [
					],
					zichanleibie: [
					],
					guigexinghao: [
					],
					caigoujine: [
						{ validator: validateNumber, trigger: 'blur' },
					],
					caigouriqi: [
					],
					shiyongnianxian: [
					],
					zichanshuliang: [
						{ validator: validateIntNumber, trigger: 'blur' },
					],
					zichanzhuangtai: [
					],
					cunfangdidian: [
					],
					zichanjingzhi: [
					],
					weixiucishu: [
						{ validator: validateIntNumber, trigger: 'blur' },
					],
					shangciweixiuriqi: [
					],
					xiangguanwendang: [
					],
					danganjilu: [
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
						if(o=='fengmian'){
							this.ruleForm.fengmian = obj[o];
							this.ro.fengmian = true;
							continue;
						}
						if(o=='zichanleibie'){
							this.ruleForm.zichanleibie = obj[o];
							this.ro.zichanleibie = true;
							continue;
						}
						if(o=='guigexinghao'){
							this.ruleForm.guigexinghao = obj[o];
							this.ro.guigexinghao = true;
							continue;
						}
						if(o=='caigoujine'){
							this.ruleForm.caigoujine = obj[o];
							this.ro.caigoujine = true;
							continue;
						}
						if(o=='caigouriqi'){
							this.ruleForm.caigouriqi = obj[o];
							this.ro.caigouriqi = true;
							continue;
						}
						if(o=='shiyongnianxian'){
							this.ruleForm.shiyongnianxian = obj[o];
							this.ro.shiyongnianxian = true;
							continue;
						}
						if(o=='zichanshuliang'){
							this.ruleForm.zichanshuliang = obj[o];
							this.ro.zichanshuliang = true;
							continue;
						}
						if(o=='zichanzhuangtai'){
							this.ruleForm.zichanzhuangtai = obj[o];
							this.ro.zichanzhuangtai = true;
							continue;
						}
						if(o=='cunfangdidian'){
							this.ruleForm.cunfangdidian = obj[o];
							this.ro.cunfangdidian = true;
							continue;
						}
						if(o=='zichanjingzhi'){
							this.ruleForm.zichanjingzhi = obj[o];
							this.ro.zichanjingzhi = true;
							continue;
						}
						if(o=='weixiucishu'){
							this.ruleForm.weixiucishu = obj[o];
							this.ro.weixiucishu = true;
							continue;
						}
						if(o=='shangciweixiuriqi'){
							this.ruleForm.shangciweixiuriqi = obj[o];
							this.ro.shangciweixiuriqi = true;
							continue;
						}
						if(o=='xiangguanwendang'){
							this.ruleForm.xiangguanwendang = obj[o];
							this.ro.xiangguanwendang = true;
							continue;
						}
						if(o=='danganjilu'){
							this.ruleForm.danganjilu = obj[o];
							this.ro.danganjilu = true;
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
				this.zichanzhuangtaiOptions = "闲置,维修中,报废,使用中".split(',')
			
			},
			// 多级联动参数

			async info(id) {
				await this.$http({
					url: `zichanxinxi/info/${id}`,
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
					if(this.ruleForm.fengmian!=null) {
						this.ruleForm.fengmian = this.ruleForm.fengmian.replace(new RegExp(this.$base.url,"g"),"");
					}
					if(this.ruleForm.xiangguanwendang!=null) {
						this.ruleForm.xiangguanwendang = this.ruleForm.xiangguanwendang.replace(new RegExp(this.$base.url,"g"),"");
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
								}
							}
							await this.$http({
								url: `zichanxinxi/${!this.ruleForm.id ? "save" : "update"}`,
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
											this.parent.zichanxinxiCrossAddOrUpdateFlag = false;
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
				this.parent.zichanxinxiCrossAddOrUpdateFlag = false;
			},
			fengmianUploadChange(fileUrls) {
				this.ruleForm.fengmian = fileUrls;
			},
			xiangguanwendangUploadChange(fileUrls) {
				this.ruleForm.xiangguanwendang = fileUrls;
			},
			AILongClick(e, name, colLength) {
				let text = ''
				if(this.ruleForm.zichanmingcheng) {
					text += ('资产名称 ' + this.ruleForm.zichanmingcheng + '，')
				}
				if(this.ruleForm.fengmian) {
					text += ('封面 ' + this.ruleForm.fengmian + '，')
				}
				if(this.ruleForm.zichanleibie) {
					text += ('资产类别 ' + this.ruleForm.zichanleibie + '，')
				}
				if(this.ruleForm.guigexinghao) {
					text += ('规格型号 ' + this.ruleForm.guigexinghao + '，')
				}
				if(this.ruleForm.caigoujine) {
					text += ('采购金额 ' + this.ruleForm.caigoujine + '，')
				}
				if(this.ruleForm.caigouriqi) {
					text += ('采购日期 ' + this.ruleForm.caigouriqi + '，')
				}
				if(this.ruleForm.shiyongnianxian) {
					text += ('使用年限 ' + this.ruleForm.shiyongnianxian + '，')
				}
				if(this.ruleForm.zichanzhuangtai) {
					text += ('资产状态 ' + this.ruleForm.zichanzhuangtai + '，')
				}
				if(this.ruleForm.cunfangdidian) {
					text += ('存放地点 ' + this.ruleForm.cunfangdidian + '，')
				}
				if(this.ruleForm.zichanjingzhi) {
					text += ('资产净值 ' + this.ruleForm.zichanjingzhi + '，')
				}
				if(this.ruleForm.weixiucishu) {
					text += ('维修次数 ' + this.ruleForm.weixiucishu + '，')
				}
				if(this.ruleForm.shangciweixiuriqi) {
					text += ('上次维修日期 ' + this.ruleForm.shangciweixiuriqi + '，')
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
