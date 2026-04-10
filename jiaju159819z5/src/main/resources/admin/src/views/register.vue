<template>
	<div>
		<div class="register-container" :style="{'backgroundImage': indexBgUrl?`url(${$base.url + indexBgUrl})`:''}">
			<el-form v-if="pageFlag=='register'" ref="ruleForm" class="rgs-form animate__animated animate__" :model="ruleForm" :rules="rules">
				<div class="rgs-form2">
					<div class="title">基于SpringBoot+Vue的智能家居设备管理系统的设计与实现</div>
					<el-form-item class="list-item" v-if="tableName=='jiatingchengyuan'">
						<div class="lable" :class="changeRules('chengyuanzhanghao')?'required':''">成员账号：</div>
						<el-input  v-model="ruleForm.chengyuanzhanghao" :readonly="ro.chengyuanzhanghao" autocomplete="off" placeholder="成员账号"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='jiatingchengyuan'">
						<div class="lable" :class="changeRules('mima')?'required':''">密码：</div>
						<el-input  v-model="ruleForm.mima" :readonly="ro.mima" autocomplete="off" placeholder="密码"  type="password"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='jiatingchengyuan'">
						<div class="lable" :class="changeRules('mima')?'required':''">确认密码：</div>
						<el-input  v-model="ruleForm.mima2" autocomplete="off" placeholder="确认密码" type="password" :readonly="ro.mima" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='jiatingchengyuan'">
						<div class="lable" :class="changeRules('chengyuanxingming')?'required':''">成员姓名：</div>
						<el-input  v-model="ruleForm.chengyuanxingming" :readonly="ro.chengyuanxingming" autocomplete="off" placeholder="成员姓名"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='jiatingchengyuan'">
						<div class="lable" :class="changeRules('xingbie')?'required':''">性别：</div>
						<el-select filterable v-model="ruleForm.xingbie" placeholder="请选择性别" :disabled="ro.xingbie">
							<el-option
								v-for="(item,index) in jiatingchengyuanxingbieOptions"
								v-bind:key="index"
								:label="item"
								:value="item">
							</el-option>
						</el-select>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='jiatingchengyuan'">
						<div class="lable" :class="changeRules('shoujihao')?'required':''">手机号：</div>
						<el-input  v-model="ruleForm.shoujihao" :readonly="ro.shoujihao" autocomplete="off" placeholder="手机号"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='jiatingchengyuan'">
						<div class="lable" :class="changeRules('touxiang')?'required':''">头像：</div>
						<file-upload
							tip="点击上传头像"
							action="file/upload"
							:limit="3"
							:multiple="true"
							:fileUrls="ruleForm.touxiang?ruleForm.touxiang:''"
							@change="jiatingchengyuantouxiangUploadChange"
						></file-upload>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='linshifangke'">
						<div class="lable" :class="changeRules('fangkezhanghao')?'required':''">访客账号：</div>
						<el-input  v-model="ruleForm.fangkezhanghao" :readonly="ro.fangkezhanghao" autocomplete="off" placeholder="访客账号"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='linshifangke'">
						<div class="lable" :class="changeRules('mima')?'required':''">密码：</div>
						<el-input  v-model="ruleForm.mima" :readonly="ro.mima" autocomplete="off" placeholder="密码"  type="password"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='linshifangke'">
						<div class="lable" :class="changeRules('mima')?'required':''">确认密码：</div>
						<el-input  v-model="ruleForm.mima2" autocomplete="off" placeholder="确认密码" type="password" :readonly="ro.mima" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='linshifangke'">
						<div class="lable" :class="changeRules('fangkexingming')?'required':''">访客姓名：</div>
						<el-input  v-model="ruleForm.fangkexingming" :readonly="ro.fangkexingming" autocomplete="off" placeholder="访客姓名"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='linshifangke'">
						<div class="lable" :class="changeRules('xingbie')?'required':''">性别：</div>
						<el-select filterable v-model="ruleForm.xingbie" placeholder="请选择性别" :disabled="ro.xingbie">
							<el-option
								v-for="(item,index) in linshifangkexingbieOptions"
								v-bind:key="index"
								:label="item"
								:value="item">
							</el-option>
						</el-select>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='linshifangke'">
						<div class="lable" :class="changeRules('shoujihao')?'required':''">手机号：</div>
						<el-input  v-model="ruleForm.shoujihao" :readonly="ro.shoujihao" autocomplete="off" placeholder="手机号"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='linshifangke'">
						<div class="lable" :class="changeRules('shebeileixing')?'required':''">设备类型：</div>
						<el-select filterable v-model="ruleForm.shebeileixing" placeholder="请选择设备类型" :disabled="ro.shebeileixing">
							<el-option
								v-for="(item,index) in linshifangkeshebeileixingOptions"
								v-bind:key="index"
								:label="item"
								:value="item">
							</el-option>
						</el-select>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='linshifangke'">
						<div class="lable" :class="changeRules('touxiang')?'required':''">头像：</div>
						<file-upload
							tip="点击上传头像"
							action="file/upload"
							:limit="3"
							:multiple="true"
							:fileUrls="ruleForm.touxiang?ruleForm.touxiang:''"
							@change="linshifangketouxiangUploadChange"
						></file-upload>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yunweizhichirenyuan'">
						<div class="lable" :class="changeRules('yunweizhanghao')?'required':''">运维账号：</div>
						<el-input  v-model="ruleForm.yunweizhanghao" :readonly="ro.yunweizhanghao" autocomplete="off" placeholder="运维账号"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yunweizhichirenyuan'">
						<div class="lable" :class="changeRules('mima')?'required':''">密码：</div>
						<el-input  v-model="ruleForm.mima" :readonly="ro.mima" autocomplete="off" placeholder="密码"  type="password"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yunweizhichirenyuan'">
						<div class="lable" :class="changeRules('mima')?'required':''">确认密码：</div>
						<el-input  v-model="ruleForm.mima2" autocomplete="off" placeholder="确认密码" type="password" :readonly="ro.mima" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yunweizhichirenyuan'">
						<div class="lable" :class="changeRules('yunweixingming')?'required':''">运维姓名：</div>
						<el-input  v-model="ruleForm.yunweixingming" :readonly="ro.yunweixingming" autocomplete="off" placeholder="运维姓名"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yunweizhichirenyuan'">
						<div class="lable" :class="changeRules('xingbie')?'required':''">性别：</div>
						<el-select filterable v-model="ruleForm.xingbie" placeholder="请选择性别" :disabled="ro.xingbie">
							<el-option
								v-for="(item,index) in yunweizhichirenyuanxingbieOptions"
								v-bind:key="index"
								:label="item"
								:value="item">
							</el-option>
						</el-select>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yunweizhichirenyuan'">
						<div class="lable" :class="changeRules('shoujihao')?'required':''">手机号：</div>
						<el-input  v-model="ruleForm.shoujihao" :readonly="ro.shoujihao" autocomplete="off" placeholder="手机号"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yunweizhichirenyuan'">
						<div class="lable" :class="changeRules('touxiang')?'required':''">头像：</div>
						<file-upload
							tip="点击上传头像"
							action="file/upload"
							:limit="3"
							:multiple="true"
							:fileUrls="ruleForm.touxiang?ruleForm.touxiang:''"
							@change="yunweizhichirenyuantouxiangUploadChange"
						></file-upload>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='users'">
						<div class="lable" :class="changeRules('username')?'required':''">用户名：</div>
						<el-input  v-model="ruleForm.username" :readonly="ro.username" autocomplete="off" placeholder="用户名"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='users'">
						<div class="lable" :class="changeRules('password')?'required':''">密码：</div>
						<el-input  v-model="ruleForm.password" :readonly="ro.password" autocomplete="off" placeholder="密码"  type="password"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='users'">
						<div class="lable" :class="changeRules('password')?'required':''">确认密码：</div>
						<el-input  v-model="ruleForm.password2" autocomplete="off" placeholder="确认密码" type="password" :readonly="ro.password" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='users'">
						<div class="lable" :class="changeRules('image')?'required':''">头像：</div>
						<file-upload
							tip="点击上传头像"
							action="file/upload"
							:limit="3"
							:multiple="true"
							:fileUrls="ruleForm.image?ruleForm.image:''"
							@change="usersimageUploadChange"
						></file-upload>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='users'">
						<div class="lable" :class="changeRules('role')?'required':''">角色：</div>
						<el-input  v-model="ruleForm.role" :readonly="ro.role" autocomplete="off" placeholder="角色"  type="text"  />
					</el-form-item>
					<div class="register-btn">
						<div class="register-btn1">
							<button type="button" class="r-btn" @click="login()">注册</button>
						</div>
						<div class="register-btn2">
							<div class="r-login" @click="close()">已有账号，直接登录</div>
						</div>
					</div>
				</div>
			</el-form>
		</div>
	</div>
</template>

<script>
	import 'animate.css'
export default {
	data() {
		return {
			ruleForm: {
			},
			forgetForm: {},
            pageFlag : '',
			tableName:"",
			rules: {},
			ro: {},
            jiatingchengyuanxingbieOptions: [],
            linshifangkexingbieOptions: [],
            linshifangkeshebeileixingOptions: [],
            yunweizhichirenyuanxingbieOptions: [],
			indexBgUrl: '',
		};
	},
	mounted(){
		this.pageFlag = this.$route.query.pageFlag
		if(this.$route.query.pageFlag=='register'){
			
			let table = this.$storage.get("loginTable");
			this.tableName = table;
			if(this.tableName=='jiatingchengyuan'){
				this.ruleForm = {
					chengyuanzhanghao: '',
					mima: '',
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
				this.ruleForm = {
					fangkezhanghao: '',
					mima: '',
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
				this.ruleForm = {
					yunweizhanghao: '',
					mima: '',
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
				this.ruleForm = {
					username: '',
					password: '',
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
				this.rules.chengyuanzhanghao = [{ required: true, message: '请输入成员账号', trigger: 'blur' }]
			}
			if ('jiatingchengyuan' == this.tableName) {
				this.rules.mima = [{ required: true, message: '请输入密码', trigger: 'blur' }]
			}
			if ('jiatingchengyuan' == this.tableName) {
				this.rules.chengyuanxingming = [{ required: true, message: '请输入成员姓名', trigger: 'blur' }]
			}
			if ('jiatingchengyuan' == this.tableName) {
				this.rules.xingbie = [{ required: true, message: '请输入性别', trigger: 'blur' }]
			}
			if ('jiatingchengyuan' == this.tableName) {
				this.rules.shoujihao = [{ required: true, message: '请输入手机号', trigger: 'blur' }]
			}
			if ('linshifangke' == this.tableName) {
				this.rules.fangkezhanghao = [{ required: true, message: '请输入访客账号', trigger: 'blur' }]
			}
			if ('linshifangke' == this.tableName) {
				this.rules.mima = [{ required: true, message: '请输入密码', trigger: 'blur' }]
			}
			if ('linshifangke' == this.tableName) {
				this.rules.fangkexingming = [{ required: true, message: '请输入访客姓名', trigger: 'blur' }]
			}
			if ('linshifangke' == this.tableName) {
				this.rules.xingbie = [{ required: true, message: '请输入性别', trigger: 'blur' }]
			}
			if ('linshifangke' == this.tableName) {
				this.rules.shoujihao = [{ required: true, message: '请输入手机号', trigger: 'blur' }]
			}
			if ('yunweizhichirenyuan' == this.tableName) {
				this.rules.yunweizhanghao = [{ required: true, message: '请输入运维账号', trigger: 'blur' }]
			}
			if ('yunweizhichirenyuan' == this.tableName) {
				this.rules.mima = [{ required: true, message: '请输入密码', trigger: 'blur' }]
			}
			if ('yunweizhichirenyuan' == this.tableName) {
				this.rules.yunweixingming = [{ required: true, message: '请输入运维姓名', trigger: 'blur' }]
			}
			if ('yunweizhichirenyuan' == this.tableName) {
				this.rules.xingbie = [{ required: true, message: '请输入性别', trigger: 'blur' }]
			}
			if ('yunweizhichirenyuan' == this.tableName) {
				this.rules.shoujihao = [{ required: true, message: '请输入手机号', trigger: 'blur' }]
			}
			if ('users' == this.tableName) {
				this.rules.username = [{ required: true, message: '请输入用户名', trigger: 'blur' }]
			}
			if ('users' == this.tableName) {
				this.rules.password = [{ required: true, message: '请输入密码', trigger: 'blur' }]
			}
			this.jiatingchengyuanxingbieOptions = "男,女".split(',')
			this.linshifangkexingbieOptions = "男,女".split(',')
			this.$http({
				url: `option/shebeileixing/shebeileixing`,
				method: "get",
			}).then(({ data }) => {
				if (data && data.code === 0) {
					this.linshifangkeshebeileixingOptions = data.data;
				} else {
					this.$message.error(data.msg);
				}
			});
			this.yunweizhichirenyuanxingbieOptions = "男,女".split(',')
		}
	},
	created() {
		this.$http.get('config/info?name=bRegisterBackgroundImg',).then(rs=>{this.indexBgUrl = rs.data.data?rs.data.data.value:''})
	},
	destroyed() {
		  	},
	methods: {
		changeRules(name){
			if(this.rules[name]){
				return true
			}
			return false
		},
		// 获取uuid
		getUUID () {
			return new Date().getTime();
		},
		close(){
			this.$router.push({ path: "/login" });
		},
        jiatingchengyuantouxiangUploadChange(fileUrls) {
            this.ruleForm.touxiang = fileUrls;
        },
        linshifangketouxiangUploadChange(fileUrls) {
            this.ruleForm.touxiang = fileUrls;
        },
        yunweizhichirenyuantouxiangUploadChange(fileUrls) {
            this.ruleForm.touxiang = fileUrls;
        },
        usersimageUploadChange(fileUrls) {
            this.ruleForm.image = fileUrls;
        },

        // 多级联动参数


		// 注册
		login() {
			var url=this.tableName+"/register";
			if((!this.ruleForm.chengyuanzhanghao) && `jiatingchengyuan` == this.tableName){
				this.$message.error(`成员账号不能为空`);
				return
			}
			if((!this.ruleForm.mima) && `jiatingchengyuan` == this.tableName){
				this.$message.error(`密码不能为空`);
				return
			}
			if((this.ruleForm.mima!=this.ruleForm.mima2) && `jiatingchengyuan` == this.tableName){
				this.$message.error(`两次密码输入不一致`);
				return
			}
			if((!this.ruleForm.chengyuanxingming) && `jiatingchengyuan` == this.tableName){
				this.$message.error(`成员姓名不能为空`);
				return
			}
			if((!this.ruleForm.xingbie) && `jiatingchengyuan` == this.tableName){
				this.$message.error(`性别不能为空`);
				return
			}
			if((!this.ruleForm.shoujihao) && `jiatingchengyuan` == this.tableName){
				this.$message.error(`手机号不能为空`);
				return
			}
			if(`jiatingchengyuan` == this.tableName && this.ruleForm.shoujihao &&(!this.$validate.isMobile(this.ruleForm.shoujihao))){
				this.$message.error(`手机号应输入手机格式`);
				return
			}
            if(this.ruleForm.touxiang!=null) {
                this.ruleForm.touxiang = this.ruleForm.touxiang.replace(new RegExp(this.$base.url,"g"),"");
            }
			if((!this.ruleForm.fangkezhanghao) && `linshifangke` == this.tableName){
				this.$message.error(`访客账号不能为空`);
				return
			}
			if((!this.ruleForm.mima) && `linshifangke` == this.tableName){
				this.$message.error(`密码不能为空`);
				return
			}
			if((this.ruleForm.mima!=this.ruleForm.mima2) && `linshifangke` == this.tableName){
				this.$message.error(`两次密码输入不一致`);
				return
			}
			if((!this.ruleForm.fangkexingming) && `linshifangke` == this.tableName){
				this.$message.error(`访客姓名不能为空`);
				return
			}
			if((!this.ruleForm.xingbie) && `linshifangke` == this.tableName){
				this.$message.error(`性别不能为空`);
				return
			}
			if((!this.ruleForm.shoujihao) && `linshifangke` == this.tableName){
				this.$message.error(`手机号不能为空`);
				return
			}
			if(`linshifangke` == this.tableName && this.ruleForm.shoujihao &&(!this.$validate.isMobile(this.ruleForm.shoujihao))){
				this.$message.error(`手机号应输入手机格式`);
				return
			}
            if(this.ruleForm.touxiang!=null) {
                this.ruleForm.touxiang = this.ruleForm.touxiang.replace(new RegExp(this.$base.url,"g"),"");
            }
			if((!this.ruleForm.yunweizhanghao) && `yunweizhichirenyuan` == this.tableName){
				this.$message.error(`运维账号不能为空`);
				return
			}
			if((!this.ruleForm.mima) && `yunweizhichirenyuan` == this.tableName){
				this.$message.error(`密码不能为空`);
				return
			}
			if((this.ruleForm.mima!=this.ruleForm.mima2) && `yunweizhichirenyuan` == this.tableName){
				this.$message.error(`两次密码输入不一致`);
				return
			}
			if((!this.ruleForm.yunweixingming) && `yunweizhichirenyuan` == this.tableName){
				this.$message.error(`运维姓名不能为空`);
				return
			}
			if((!this.ruleForm.xingbie) && `yunweizhichirenyuan` == this.tableName){
				this.$message.error(`性别不能为空`);
				return
			}
			if((!this.ruleForm.shoujihao) && `yunweizhichirenyuan` == this.tableName){
				this.$message.error(`手机号不能为空`);
				return
			}
			if(`yunweizhichirenyuan` == this.tableName && this.ruleForm.shoujihao &&(!this.$validate.isMobile(this.ruleForm.shoujihao))){
				this.$message.error(`手机号应输入手机格式`);
				return
			}
            if(this.ruleForm.touxiang!=null) {
                this.ruleForm.touxiang = this.ruleForm.touxiang.replace(new RegExp(this.$base.url,"g"),"");
            }
			if((!this.ruleForm.username) && `users` == this.tableName){
				this.$message.error(`用户名不能为空`);
				return
			}
			if((!this.ruleForm.password) && `users` == this.tableName){
				this.$message.error(`密码不能为空`);
				return
			}
			if((this.ruleForm.password!=this.ruleForm.password2) && `users` == this.tableName){
				this.$message.error(`两次密码输入不一致`);
				return
			}
            if(this.ruleForm.image!=null) {
                this.ruleForm.image = this.ruleForm.image.replace(new RegExp(this.$base.url,"g"),"");
            }
			this.$http({
				url: url,
				method: "post",
				data:this.ruleForm
			}).then(({ data }) => {
				if (data && data.code === 0) {
					this.$message({
						message: "注册成功",
						type: "success",
						duration: 1500,
						onClose: () => {
							this.$router.replace({ path: "/login" });
						}
					});
				} else {
					this.$message.error(data.msg);
				}
			});
		},
	}
};
</script>

<style lang="scss" scoped>
.register-container {
	position: relative;
	background: url(http://codegen.caihongy.cn/20260124/ae5e9c9ced4449f1a151ccbcbb3aa048.jpg);
	background-repeat: no-repeat;
	background-size: cover !important;
	background: url(http://codegen.caihongy.cn/20260124/ae5e9c9ced4449f1a151ccbcbb3aa048.jpg);
	display: flex;
	width: 100%;
	min-height: 100vh;
	justify-content: center;
	align-items: center;
	background-position: top center;
	.rgs-form {
		.rgs-form2 {
		width: 100%;
		}
		border-radius: 16px;
		padding: 30px 0 20px 0;
		box-shadow: none;
		margin: 20px auto;
		z-index: 1;
		align-content: center;
		background: #fff;
		display: flex;
		width: 600px;
		align-items: center;
		flex-wrap: wrap;
		height: auto;
		.title {
			margin: 0 0 20px 0;
			text-shadow: none;
			color: #1678ff;
			font-weight: 600;
			width: auto;
			font-size: 18px;
			line-height: 1;
			text-align: center;
			order: -2;
		}
		.list-item {
			border: 1px solid #ddd;
			border-radius: 8px;
			padding: 0 0 0 130px;
			margin: 0 auto 15px;
			width: 80%;
			position: relative;
			height: auto;
			/deep/ .el-form-item__content {
				display: block;
			}
			.lable {
				padding: 0 10px 0 0;
				color: #333;
				left: -130px;
				width: 130px;
				font-size: 14px;
				line-height: 44px;
				position: absolute !important;
				text-align: right;
			}
			.el-input {
				width: 100%;
			}
			.el-input /deep/ .el-input__inner {
				border: 0px solid #ddd;
				border-radius: 0px;
				padding: 0 10px;
				color: #333;
				background: none;
				width: 100%;
				font-size: 14px;
				height: 44px;
			}
			.el-input /deep/ .el-input__inner:focus {
				border: none;
				border-radius: 0px;
				padding: 0 10px;
				box-shadow: none;
				color: #333;
				background: none;
				width: 100%;
				font-size: 14px;
				height: 44px;
			}
			.el-input-number {
				width: 100%;
			}
			.el-input-number /deep/ .el-input__inner {
				text-align: center;
				border: 0px solid #ddd;
				border-radius: 0px;
				padding: 0 10px;
				color: #333;
				background: none;
				width: 100%;
				font-size: 14px;
				height: 44px;
			}
			.el-input-number /deep/ .el-input__inner:focus {
				border: none;
				border-radius: 0px;
				padding: 0 10px;
				box-shadow: none;
				color: #333;
				background: none;
				width: 100%;
				font-size: 14px;
				height: 44px;
			}
			.el-input-number /deep/ .el-input-number__decrease {
				display: none;
			}
			.el-input-number /deep/ .el-input-number__increase {
				display: none;
			}
			.el-select {
				width: 100%;
			}
			.el-select /deep/ .el-input__inner {
				border: 0px solid #ddd;
				border-radius: 0px;
				padding: 0 10px;
				color: #666;
				background: none;
				width: 100%;
				font-size: 14px;
				height: 44px;
			}
			.el-select /deep/ .el-input__inner:focus {
				border: none;
				border-radius: 0px;
				padding: 0 10px;
				box-shadow: none;
				color: #333;
				background: none;
				width: 100%;
				font-size: 14px;
				height: 44px;
			}
			.el-date-editor {
				width: 100%;
			}
			.el-date-editor /deep/ .el-input__inner {
				border: 0px solid #ddd;
				border-radius: 0px;
				padding: 0 10px 0 30px;
				color: #666;
				background: none;
				width: 100%;
				font-size: 14px;
				height: 44px;
			}
			.el-date-editor /deep/ .el-input__inner:focus {
				border: none;
				border-radius: 0px;
				padding: 0 10px 0 30px;
				box-shadow: none;
				color: #333;
				background: none;
				width: 100%;
				font-size: 14px;
				height: 44px;
			}
			.el-date-editor.el-input {
				width: 100%;
			}
			/deep/ .el-upload--picture-card {
				background: transparent;
				border: 0;
				border-radius: 0;
				width: auto;
				height: auto;
				line-height: initial;
				vertical-align: middle;
			}
			/deep/ .upload .upload-img {
				border: 1px solid #ddd;
				cursor: pointer;
				border-radius: 8px;
				margin: 5px 0 0 0;
				color: #999;
				width: 60px;
				font-size: 24px;
				line-height: 60px;
				text-align: center;
				height: 60px;
			}
			/deep/ .el-upload-list .el-upload-list__item {
				border: 1px solid #ddd;
				cursor: pointer;
				border-radius: 8px;
				margin: 5px 0 0 0;
				color: #999;
				width: 60px;
				font-size: 24px;
				line-height: 60px;
				text-align: center;
				height: 60px;
			}
			/deep/ .el-upload .el-icon-plus {
				border: 1px solid #ddd;
				cursor: pointer;
				border-radius: 8px;
				margin: 5px 0 0 0;
				color: #999;
				width: 60px;
				font-size: 24px;
				line-height: 60px;
				text-align: center;
				height: 60px;
			}
			/deep/ .el-upload__tip {
				margin: 0;
				color: #838fa1;
				line-height: 24px;
			}
			/deep/ .el-input__inner::placeholder {
				color: #999;
				font-size: 14px;
			}
			.required {
				position: relative;
			}
			.required::after{
				color: red;
				left: 120px;
				position: absolute;
				content: "*";
			}
			.editor {
				border-radius: 10px;
				margin: 10px;
				width: auto;
				height: auto;
			}
			.editor>.avatar-uploader {
				line-height: 0;
				height: 0;
			}
		}
		.list-item.email {
			input {
				border: 0px solid #ddd;
				border-radius: 0px 0 0 0px;
				padding: 0 10px;
				box-shadow: none;
				margin: 0;
				outline: none;
				color: #606266;
				background: none;
				flex: 1;
				width: 100%;
				font-size: 14px;
				height: 44px;
			}
			input:focus {
				border: none;
				border-radius: 0px 0 0 0px;
				padding: 0 10px;
				box-shadow: none;
				color: #333;
				flex: 1;
				background: none;
				width: 100%;
				font-size: 14px;
				height: 44px;
			}
			input::placeholder {
				color: #999;
				font-size: 14px;
			}
			button {
				border: 0;
				cursor: pointer;
				border-radius: 0 6px 6px 0;
				padding: 0;
				box-shadow: none;
				margin: 0;
				outline: none;
				color: #fff;
				background: #1678ff;
				width: 110px;
				font-size: 15px;
				height: 44px;
			}
			button:hover {
				opacity: 0.8;
			}
		}
		.register-btn {
			margin: 0 auto;
			width: 80%;
		}
		.register-btn1 {
			width: 100%;
		}
		.register-btn2 {
			margin: 10px 0;
			width: 100%;
			text-align: center;
		}
		.r-btn {
			border: 0;
			cursor: pointer;
			padding: 0 10px;
			margin: 20px auto 5px;
			color: #fff;
			display: block;
			font-size: 16px;
			border-radius: 8px;
			box-shadow: none;
			outline: none;
			background: #1678ff;
			width: 100%;
			height: 50px;
		}
		.r-btn:hover {
			opacity: 0.8;
		}
		.r-login {
			cursor: pointer;
			padding: 0 10%;
			color: rgba(159, 159, 159, 1);
			display: inline-block;
			text-decoration: underline;
			font-size: 14px;
			line-height: 1;
		}
		.r-login:hover {
			opacity: 0.5;
		}
	}
}
	
	::-webkit-scrollbar {
	  display: none;
	}
</style>
