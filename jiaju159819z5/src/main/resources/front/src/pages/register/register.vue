<template>
	<div>

		<div class="container" :style="{'backgroundImage': indexBgUrl?`url(${$config.baseUrl + indexBgUrl})`:''}">
			<el-form class='rgs-form animate__animated animate__' v-if="pageFlag=='register'" ref="registerForm" :model="registerForm" :rules="rules">
				<div class="rgs-form2">
					<div class="title">基于SpringBoot+Vue的智能家居设备管理系统的设计与实现注册</p></div>
					<el-form-item class="list-item" v-if="tableName=='jiatingchengyuan'" prop="chengyuanzhanghao">
						<div class="label" :class="changeRules('chengyuanzhanghao')?'required':''">成员账号：</div>
						<el-input v-model="registerForm.chengyuanzhanghao" :readonly="ro.chengyuanzhanghao" placeholder="请输入成员账号" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='jiatingchengyuan'" prop="mima">
						<div class="label" :class="changeRules('mima')?'required':''">密码：</div>
						<el-input v-model="registerForm.mima" type="password" placeholder="请输入密码"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='jiatingchengyuan'" prop="mima2">
						<div class="label" :class="changeRules('mima')?'required':''">确认密码：</div>
						<el-input v-model="registerForm.mima2" type="password" placeholder="请再次输入密码" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='jiatingchengyuan'" prop="chengyuanxingming">
						<div class="label" :class="changeRules('chengyuanxingming')?'required':''">成员姓名：</div>
						<el-input v-model="registerForm.chengyuanxingming" :readonly="ro.chengyuanxingming" placeholder="请输入成员姓名" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='jiatingchengyuan'" prop="xingbie">
						<div class="label" :class="changeRules('xingbie')?'required':''">性别：</div>
						<el-select filterable v-model="registerForm.xingbie" placeholder="请选择性别" :disabled="ro.xingbie">
							<el-option
								v-for="(item,index) in jiatingchengyuanxingbieOptions"
								:key="index"
								:label="item"
								:value="item">
							</el-option>
						</el-select>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='jiatingchengyuan'" prop="shoujihao">
						<div class="label" :class="changeRules('shoujihao')?'required':''">手机号：</div>
						<el-input v-model="registerForm.shoujihao" :readonly="ro.shoujihao" placeholder="请输入手机号" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='jiatingchengyuan'" prop="touxiang">
						<div class="label" :class="changeRules('touxiang')?'required':''">头像：</div>
						<file-upload
							tip="点击上传头像"
							action="file/upload"
							:limit="1"
							:multiple="true"
							:fileUrls="registerForm.touxiang?registerForm.touxiang:''"
							@change="jiatingchengyuantouxiangUploadChange"
						></file-upload>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='linshifangke'" prop="fangkezhanghao">
						<div class="label" :class="changeRules('fangkezhanghao')?'required':''">访客账号：</div>
						<el-input v-model="registerForm.fangkezhanghao" :readonly="ro.fangkezhanghao" placeholder="请输入访客账号" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='linshifangke'" prop="mima">
						<div class="label" :class="changeRules('mima')?'required':''">密码：</div>
						<el-input v-model="registerForm.mima" type="password" placeholder="请输入密码"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='linshifangke'" prop="mima2">
						<div class="label" :class="changeRules('mima')?'required':''">确认密码：</div>
						<el-input v-model="registerForm.mima2" type="password" placeholder="请再次输入密码" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='linshifangke'" prop="fangkexingming">
						<div class="label" :class="changeRules('fangkexingming')?'required':''">访客姓名：</div>
						<el-input v-model="registerForm.fangkexingming" :readonly="ro.fangkexingming" placeholder="请输入访客姓名" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='linshifangke'" prop="xingbie">
						<div class="label" :class="changeRules('xingbie')?'required':''">性别：</div>
						<el-select filterable v-model="registerForm.xingbie" placeholder="请选择性别" :disabled="ro.xingbie">
							<el-option
								v-for="(item,index) in linshifangkexingbieOptions"
								:key="index"
								:label="item"
								:value="item">
							</el-option>
						</el-select>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='linshifangke'" prop="shoujihao">
						<div class="label" :class="changeRules('shoujihao')?'required':''">手机号：</div>
						<el-input v-model="registerForm.shoujihao" :readonly="ro.shoujihao" placeholder="请输入手机号" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='linshifangke'" prop="shebeileixing">
						<div class="label" :class="changeRules('shebeileixing')?'required':''">设备类型：</div>
						<el-select filterable v-model="registerForm.shebeileixing" placeholder="请选择设备类型" :disabled="ro.shebeileixing">
							<el-option
								v-for="(item,index) in linshifangkeshebeileixingOptions"
								:key="index"
								:label="item"
								:value="item">
							</el-option>
						</el-select>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='linshifangke'" prop="touxiang">
						<div class="label" :class="changeRules('touxiang')?'required':''">头像：</div>
						<file-upload
							tip="点击上传头像"
							action="file/upload"
							:limit="1"
							:multiple="true"
							:fileUrls="registerForm.touxiang?registerForm.touxiang:''"
							@change="linshifangketouxiangUploadChange"
						></file-upload>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yunweizhichirenyuan'" prop="yunweizhanghao">
						<div class="label" :class="changeRules('yunweizhanghao')?'required':''">运维账号：</div>
						<el-input v-model="registerForm.yunweizhanghao" :readonly="ro.yunweizhanghao" placeholder="请输入运维账号" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yunweizhichirenyuan'" prop="mima">
						<div class="label" :class="changeRules('mima')?'required':''">密码：</div>
						<el-input v-model="registerForm.mima" type="password" placeholder="请输入密码"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yunweizhichirenyuan'" prop="mima2">
						<div class="label" :class="changeRules('mima')?'required':''">确认密码：</div>
						<el-input v-model="registerForm.mima2" type="password" placeholder="请再次输入密码" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yunweizhichirenyuan'" prop="yunweixingming">
						<div class="label" :class="changeRules('yunweixingming')?'required':''">运维姓名：</div>
						<el-input v-model="registerForm.yunweixingming" :readonly="ro.yunweixingming" placeholder="请输入运维姓名" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yunweizhichirenyuan'" prop="xingbie">
						<div class="label" :class="changeRules('xingbie')?'required':''">性别：</div>
						<el-select filterable v-model="registerForm.xingbie" placeholder="请选择性别" :disabled="ro.xingbie">
							<el-option
								v-for="(item,index) in yunweizhichirenyuanxingbieOptions"
								:key="index"
								:label="item"
								:value="item">
							</el-option>
						</el-select>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yunweizhichirenyuan'" prop="shoujihao">
						<div class="label" :class="changeRules('shoujihao')?'required':''">手机号：</div>
						<el-input v-model="registerForm.shoujihao" :readonly="ro.shoujihao" placeholder="请输入手机号" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yunweizhichirenyuan'" prop="touxiang">
						<div class="label" :class="changeRules('touxiang')?'required':''">头像：</div>
						<file-upload
							tip="点击上传头像"
							action="file/upload"
							:limit="1"
							:multiple="true"
							:fileUrls="registerForm.touxiang?registerForm.touxiang:''"
							@change="yunweizhichirenyuantouxiangUploadChange"
						></file-upload>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='users'" prop="username">
						<div class="label" :class="changeRules('username')?'required':''">用户名：</div>
						<el-input v-model="registerForm.username" :readonly="ro.username" placeholder="请输入用户名" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='users'" prop="password">
						<div class="label" :class="changeRules('password')?'required':''">密码：</div>
						<el-input v-model="registerForm.password" type="password" placeholder="请输入密码"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='users'" prop="password2">
						<div class="label" :class="changeRules('password')?'required':''">确认密码：</div>
						<el-input v-model="registerForm.password2" type="password" placeholder="请再次输入密码" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='users'" prop="image">
						<div class="label" :class="changeRules('image')?'required':''">头像：</div>
						<file-upload
							tip="点击上传头像"
							action="file/upload"
							:limit="1"
							:multiple="true"
							:fileUrls="registerForm.image?registerForm.image:''"
							@change="usersimageUploadChange"
						></file-upload>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='users'" prop="role">
						<div class="label" :class="changeRules('role')?'required':''">角色：</div>
						<el-input v-model="registerForm.role" :readonly="ro.role" placeholder="请输入角色" />
					</el-form-item>
					<div class="register-btn">
						<div class="register-btn1">
							<el-button class="register_btn" type="primary" @click="submitForm('registerForm')">注册</el-button>
						</div>
						<div class="register-btn2">
							<router-link class="has_btn" to="/login">已有账号，直接登录</router-link>
						</div>
					</div>
				</div>
				<div class="idea1"></div>
				<div class="idea2"></div>
			</el-form>
		</div>
	</div>
</div>
</template>

<script>
	import 'animate.css';

export default {
    //数据集合
    data() {
		return {
            pageFlag : '',
			tableName: '',
			registerForm: {},
			forgetForm: {},
			rules: {},
			ro: {},
			requiredRules: {},
            jiatingchengyuanxingbieOptions: [],
            linshifangkexingbieOptions: [],
            linshifangkeshebeileixingOptions: [],
            yunweizhichirenyuanxingbieOptions: [],
			indexBgUrl: '',
		}
    },
	mounted() {
		if(this.$route.query.pageFlag=='register'){
			this.tableName = this.$route.query.role;
			if(this.tableName=='jiatingchengyuan'){
				this.registerForm = {
					chengyuanzhanghao: '',
					mima: '',
					mima2: '',
					chengyuanxingming: '',
					xingbie: '',
					shoujihao: '',
					touxiang: '',
					status: '',
				}
				this.ro = {
					chengyuanzhanghao: false,
					mima: false,
					chengyuanxingming: false,
					xingbie: false,
					shoujihao: false,
					touxiang: false,
					status: false,
				}
			}
			if(this.tableName=='linshifangke'){
				this.registerForm = {
					fangkezhanghao: '',
					mima: '',
					mima2: '',
					fangkexingming: '',
					xingbie: '',
					shoujihao: '',
					shebeileixing: '',
					touxiang: '',
					status: '',
				}
				this.ro = {
					fangkezhanghao: false,
					mima: false,
					fangkexingming: false,
					xingbie: false,
					shoujihao: false,
					shebeileixing: true,
					touxiang: false,
					status: false,
				}
			}
			if(this.tableName=='yunweizhichirenyuan'){
				this.registerForm = {
					yunweizhanghao: '',
					mima: '',
					mima2: '',
					yunweixingming: '',
					xingbie: '',
					shoujihao: '',
					touxiang: '',
					status: '',
				}
				this.ro = {
					yunweizhanghao: false,
					mima: false,
					yunweixingming: false,
					xingbie: false,
					shoujihao: false,
					touxiang: false,
					status: false,
				}
			}
			if(this.tableName=='users'){
				this.registerForm = {
					username: '',
					password: '',
					password2: '',
					image: '',
					role: '',
				}
				this.ro = {
					username: false,
					password: false,
					image: false,
					role: false,
				}
			}
			if ('jiatingchengyuan' == this.tableName) {
				this.rules.chengyuanzhanghao = [{ required: true, message: '请输入成员账号', trigger: 'blur' }];
				this.requiredRules.chengyuanzhanghao = [{ required: true, message: '请输入成员账号', trigger: 'blur' }]
				this.rules.mima = [{ required: true, message: '请输入密码', trigger: 'blur' }];
				this.requiredRules.mima = [{ required: true, message: '请输入密码', trigger: 'blur' }]
				this.rules.chengyuanxingming = [{ required: true, message: '请输入成员姓名', trigger: 'blur' }];
				this.requiredRules.chengyuanxingming = [{ required: true, message: '请输入成员姓名', trigger: 'blur' }]
				this.jiatingchengyuanxingbieOptions = "男,女".split(',');
				this.rules.xingbie = [{ required: true, message: '请输入性别', trigger: 'blur' }];
				this.requiredRules.xingbie = [{ required: true, message: '请输入性别', trigger: 'blur' }]
				this.rules.shoujihao = [{ required: true, validator: this.$validate.isMobileNotNull, trigger: 'blur' }];
				this.requiredRules.shoujihao = [{ required: true, message: '请输入手机号', trigger: 'blur' }]
				this.rules.status = [{ required: true, validator: this.$validate.isIntNumer, trigger: 'blur' }];
			}
			if ('linshifangke' == this.tableName) {
				this.rules.fangkezhanghao = [{ required: true, message: '请输入访客账号', trigger: 'blur' }];
				this.requiredRules.fangkezhanghao = [{ required: true, message: '请输入访客账号', trigger: 'blur' }]
				this.rules.mima = [{ required: true, message: '请输入密码', trigger: 'blur' }];
				this.requiredRules.mima = [{ required: true, message: '请输入密码', trigger: 'blur' }]
				this.rules.fangkexingming = [{ required: true, message: '请输入访客姓名', trigger: 'blur' }];
				this.requiredRules.fangkexingming = [{ required: true, message: '请输入访客姓名', trigger: 'blur' }]
				this.linshifangkexingbieOptions = "男,女".split(',');
				this.rules.xingbie = [{ required: true, message: '请输入性别', trigger: 'blur' }];
				this.requiredRules.xingbie = [{ required: true, message: '请输入性别', trigger: 'blur' }]
				this.rules.shoujihao = [{ required: true, validator: this.$validate.isMobileNotNull, trigger: 'blur' }];
				this.requiredRules.shoujihao = [{ required: true, message: '请输入手机号', trigger: 'blur' }]
				this.$http({
					url: `option/shebeileixing/shebeileixing`,
					method: "get",
				}).then(({ data }) => {
					if (data && data.code === 0) {
						this.linshifangkeshebeileixingOptions = data.data;
					}
				});
				this.rules.status = [{ required: true, validator: this.$validate.isIntNumer, trigger: 'blur' }];
			}
			if ('yunweizhichirenyuan' == this.tableName) {
				this.rules.yunweizhanghao = [{ required: true, message: '请输入运维账号', trigger: 'blur' }];
				this.requiredRules.yunweizhanghao = [{ required: true, message: '请输入运维账号', trigger: 'blur' }]
				this.rules.mima = [{ required: true, message: '请输入密码', trigger: 'blur' }];
				this.requiredRules.mima = [{ required: true, message: '请输入密码', trigger: 'blur' }]
				this.rules.yunweixingming = [{ required: true, message: '请输入运维姓名', trigger: 'blur' }];
				this.requiredRules.yunweixingming = [{ required: true, message: '请输入运维姓名', trigger: 'blur' }]
				this.yunweizhichirenyuanxingbieOptions = "男,女".split(',');
				this.rules.xingbie = [{ required: true, message: '请输入性别', trigger: 'blur' }];
				this.requiredRules.xingbie = [{ required: true, message: '请输入性别', trigger: 'blur' }]
				this.rules.shoujihao = [{ required: true, validator: this.$validate.isMobileNotNull, trigger: 'blur' }];
				this.requiredRules.shoujihao = [{ required: true, message: '请输入手机号', trigger: 'blur' }]
				this.rules.status = [{ required: true, validator: this.$validate.isIntNumer, trigger: 'blur' }];
			}
			if ('users' == this.tableName) {
				this.rules.username = [{ required: true, message: '请输入用户名', trigger: 'blur' }];
				this.requiredRules.username = [{ required: true, message: '请输入用户名', trigger: 'blur' }]
				this.rules.password = [{ required: true, message: '请输入密码', trigger: 'blur' }];
				this.requiredRules.password = [{ required: true, message: '请输入密码', trigger: 'blur' }]
			}
		}
	},
    created() {
		this.$http.get('config/info?name=fRegisterBackgroudImg',).then(rs=>{this.indexBgUrl = rs.data.data?rs.data.data.value:''})
		this.pageFlag = this.$route.query.pageFlag;
    },
    //方法集合
    methods: {
		changeRules(name){
			if(this.requiredRules[name]){
				return true
			}
			return false
		},
		// 获取uuid
		getUUID () {
			return new Date().getTime();
		},
        // 下二随
		jiatingchengyuantouxiangUploadChange(fileUrls) {
			this.registerForm.touxiang = fileUrls.replace(new RegExp(this.$config.baseUrl,"g"),"");
		},
		linshifangketouxiangUploadChange(fileUrls) {
			this.registerForm.touxiang = fileUrls.replace(new RegExp(this.$config.baseUrl,"g"),"");
		},
		yunweizhichirenyuantouxiangUploadChange(fileUrls) {
			this.registerForm.touxiang = fileUrls.replace(new RegExp(this.$config.baseUrl,"g"),"");
		},
		usersimageUploadChange(fileUrls) {
			this.registerForm.image = fileUrls.replace(new RegExp(this.$config.baseUrl,"g"),"");
		},

		// 多级联动参数


		submitForm(formName) {
			this.$refs[formName].validate((valid) => {
				if (valid) {
					var url=this.tableName+"/register";
					if(`jiatingchengyuan` == this.tableName && this.registerForm.mima!=this.registerForm.mima2) {
						this.$message.error(`两次密码输入不一致`);
						return
					}
					if(`linshifangke` == this.tableName && this.registerForm.mima!=this.registerForm.mima2) {
						this.$message.error(`两次密码输入不一致`);
						return
					}
					if(`yunweizhichirenyuan` == this.tableName && this.registerForm.mima!=this.registerForm.mima2) {
						this.$message.error(`两次密码输入不一致`);
						return
					}
					if(`users` == this.tableName && this.registerForm.password!=this.registerForm.password2) {
						this.$message.error(`两次密码输入不一致`);
						return
					}
					this.$http.post(url, this.registerForm).then(res => {
						if (res.data.code === 0) {
							this.$message({
								message: '注册成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.$router.push('/login');
								}
							});
						} else {
							this.$message.error(res.data.msg);
						}
					});
				} else {
					return false;
				}
			});
		},
		resetForm(formName) {
			this.$refs[formName].resetFields();
		},
    }
}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	.container {
		background-repeat: no-repeat;
		background-size: cover !important;
		background: url(http://codegen.caihongy.cn/20250831/082361c69f194ec19b5952b7eff6af89.jpg);
		display: flex;
		width: 100%;
		min-height: 100vh;
		justify-content: center;
		align-items: center;
		background-position: center center;
		position: relative;
		background: url(http://codegen.caihongy.cn/20250831/082361c69f194ec19b5952b7eff6af89.jpg);
		.rgs-form {
			border-radius: 0;
			padding: 20px 40px;
			box-shadow: 0 0px 0px rgba(0, 0, 0, .5);
			margin: 20px auto 20px 300px ;
			z-index: 10;
			background: rgba(255,255,255,.5);
			width: 600px;
			height: auto;
			.rgs-form2 {
				width: 100%;
				.title {
					margin: 0 0 20px -30%;
					text-shadow: none;
					color: #000;
					width: 160%;
					font-size: 24px;
					line-height: 44px;
					text-align: center;
				}
				.subtitle {
					margin: 0 0 10px 0;
					text-shadow: 4px 4px 2px rgba(64, 158, 255, .5);
					color: rgba(64, 158, 255, 1);
					width: 100%;
					font-size: 20px;
					line-height: 44px;
					text-align: center;
				}
				.list-item {
					padding: 0;
					margin: 0 auto 15px;
					width: 100%;
					border-color: #157ED230;
					border-width: 1px;
					position: relative;
					border-style: solid;
					height: auto;
					/deep/.el-form-item__content {
						padding: 0 0 0 140px;
						display: block;
						width: 100%;
						.label {
							padding: 0 5px 0 0;
							z-index: 9;
							color: #333;
							white-space: nowrap;
							left: 0;
							width: 140px;
							font-size: 16px;
							line-height: 40px;
							position: absolute !important;
							text-align: right;
						}
						
						.required {
							position: relative;
						}
						.required::after{
							color: red;
							left: 130px;
							position: absolute;
							content: "*";
						}
						.el-input {
							flex: 1;
							width: 100%;
						}
						.el-input .el-input__inner {
							border: 0;
							border-radius: 0 20px 20px 0;
							padding: 0 10px;
							box-shadow: none;
							outline: none;
							color: #666;
							background: none;
							width: 100%;
							font-size: 14px;
							height: 40px;
						}
						.el-input .el-input__inner:focus {
							border: 0;
							border-radius: 0 20px 20px 0;
							padding: 0 10px;
							box-shadow: none;
							outline: none;
							color: #666;
							background: none;
							width: 100%;
							font-size: 14px;
							height: 40px;
						}
						.el-input-number {
							flex: 1;
							width: 100%;
						}
						.el-input-number .el-input__inner {
							text-align: left;
							border: 0;
							border-radius: 0 20px 20px 0;
							padding: 0 10px;
							box-shadow: none;
							outline: none;
							color: #666;
							background: none;
							width: 100%;
							font-size: 14px;
							height: 40px;
						}
						.el-input-number .el-input-number__decrease {
							display: none;
						}
						.el-input-number .el-input-number__increase {
							display: none;
						}
						.el-select {
							flex: 1;
							width: 100%;
						}
						.el-select .el-input__inner {
							border: 0;
							border-radius: 0 20px 20px 0;
							padding: 0 10px;
							box-shadow: none;
							outline: none;
							color: #666;
							background: none;
							width: 100%;
							font-size: 16px;
							height: 40px;
						}
						.el-select .el-input__inner:focus {
							border: 0;
							border-radius: 0 20px 20px 0;
							padding: 0 10px;
							box-shadow: none;
							outline: none;
							color: #666;
							background: none;
							width: 100%;
							font-size: 16px;
							height: 40px;
						}
						.el-date-editor {
							flex: 1;
							width: 100%;
						}
						.el-date-editor .el-input__inner {
							border: 0;
							border-radius: 0 20px 20px 0;
							padding: 0 10px 0 30px;
							box-shadow: none;
							outline: none;
							color: #666;
							background: none;
							width: 100%;
							font-size: 16px;
							height: 40px;
						}
						.el-date-editor .el-input__inner:focus {
							border: 0;
							border-radius: 0 20px 20px 0;
							padding: 0 10px 0 30px;
							box-shadow: none;
							outline: none;
							color: #666;
							background: none;
							width: 100%;
							font-size: 16px;
							height: 40px;
						}
						.el-upload--picture-card {
							background: transparent;
							border: 0;
							border-radius: 0;
							width: auto;
							height: auto;
							line-height: initial;
							vertical-align: middle;
						}
						.upload .upload-img {
							border: 1px solid #dddddd50;
							cursor: pointer;
							border-radius: 0;
							margin: 5px 0 0 0;
							color: #ddd;
							background: none;
							object-fit: cover;
							width: 60px;
							font-size: 22px;
							line-height: 60px;
							text-align: center;
							height: 60px;
						}
						.el-upload-list .el-upload-list__item {
							border: 1px solid #dddddd50;
							cursor: pointer;
							border-radius: 0;
							margin: 5px 0 0 0;
							color: #ddd;
							background: none;
							object-fit: cover;
							width: 60px;
							font-size: 22px;
							line-height: 60px;
							text-align: center;
							height: 60px;
							font-size: 14px;
							line-height: 1.8;
						}
						.el-upload .el-icon-plus {
							border: 1px solid #dddddd50;
							cursor: pointer;
							border-radius: 0;
							margin: 5px 0 0 0;
							color: #ddd;
							background: none;
							object-fit: cover;
							width: 60px;
							font-size: 22px;
							line-height: 60px;
							text-align: center;
							height: 60px;
						}
						.el-upload__tip {
							margin: 0;
							color: #333;
							font-size: 14px;
						}
						.emailInput {
							border: 0;
							border-radius: 0 20px 20px 0;
							padding: 0 10px;
							box-shadow: none;
							margin: 0;
							outline: none;
							color: #666;
							background: none;
							flex: 1;
							width: 100%;
							font-size: 14px;
							height: 40px;
						}
						.emailInput:focus {
							border: 0;
							border-radius: 0 20px 20px 0;
							padding: 0 10px;
							box-shadow: none;
							outline: none;
							color: #666;
							flex: 1;
							background: none;
							width: 100%;
							font-size: 16px;
							height: 40px;
						}
						.el-btn {
							border: 0;
							cursor: pointer;
							padding: 0 15px;
							margin: 1px;
							color: #fff;
							font-size: 15px;
							float: right;
							border-radius: 0 0px 0px 0;
							box-shadow: 0 0 0px rgba(64, 158, 255, .5);
							outline: none;
							background: #157ED2;
							width: auto;
							height: 40px;
						}
						.el-btn:hover {
							opacity: 0.5;
						}
						
						.el-input__inner::placeholder {
							color: #123;
							font-size: 16px;
						}
						input::placeholder {
							color: #123;
							font-size: 16px;
						}
						.editor {
							padding: 0 5px 0 0;
							margin: 5px 5px 5px 0;
							background: #ffffff;
							width: 100%;
							height: auto;
						}
						.editor .ql-toolbar {
							background: none;
							border-color: #eee;
						}
						.editor .ql-container {
							background: none;
							border-color: #eee;
						}
						.editor .ql-container .ql-blank::before {
							color: #999;
						}
					}
				}
				.register-btn {
					padding: 0;
					margin: 30px 0 0;
					width: 100%;
				}
				.register-btn1 {
					width: 100%;
					text-align: center;
				}
				.register-btn2 {
					width: 100%;
					text-align: center;
				}
				.register_btn {
					border: 0;
					cursor: pointer;
					padding: 0 24px;
					margin: 0 auto 10px;
					color: #fff;
					font-size: 22px;
					transition: all 0s;
					border-radius: 4px;
					outline: none;
					background: #157ED2;
					width: 100%;
					min-width: 143px;
					height: 50px;
				}
				.register_btn:hover {
					opacity: 0.8;
				}
				.has_btn {
					cursor: pointer;
					padding: 0;
					color: #333;
					display: inline-block;
					text-decoration: none;
					font-size: 16px;
					line-height: 30px;
				}
				.has_btn:hover {
					opacity: 0.5;
				}
			}
			.idea1 {
				background: red;
				display: none;
				width: 100%;
				height: 40px;
			}
			.idea2 {
				background: blue;
				display: none;
				width: 100%;
				height: 40px;
			}
		}
	}
	
	::-webkit-scrollbar {
		display: none;
	}
</style>
