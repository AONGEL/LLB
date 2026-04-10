<template>
	<div :style='{"width":"100%","padding":"10px","fontSize":"14px","color":"#666","height":"auto"}'>
		<el-form
			:style='{"border":"0px solid #e5e7eb","padding":"50px 20% 30px 10%","boxShadow":"none","borderRadius":"10px","flexWrap":"wrap","background":"#fff","display":"flex"}'
			class="add-update-preview"
			ref="ruleForm"
			:model="ruleForm"
			label-width="180px"
		>
				<el-form-item :style='{"width":"48%","margin":"0 0 20px 0"}'   v-if="flag=='jiatingchengyuan'"  label="成员账号" prop="chengyuanzhanghao">
					<el-input v-model="ruleForm.chengyuanzhanghao" :readonly="ro.chengyuanzhanghao" placeholder="成员账号" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"width":"48%","margin":"0 0 20px 0"}'   v-if="flag=='jiatingchengyuan'"  label="成员姓名" prop="chengyuanxingming">
					<el-input v-model="ruleForm.chengyuanxingming" :readonly="ro.chengyuanxingming" placeholder="成员姓名" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"width":"48%","margin":"0 0 20px 0"}' v-if="flag=='jiatingchengyuan'"  label="性别" prop="xingbie">
					<el-select filterable v-model="ruleForm.xingbie" :disabled="ro.xingbie" placeholder="请选择性别">
						<el-option
							v-for="(item,index) in jiatingchengyuanxingbieOptions"
							v-bind:key="index"
							:label="item"
							:value="item">
						</el-option>
					</el-select>
				</el-form-item>
				<el-form-item :style='{"width":"48%","margin":"0 0 20px 0"}'   v-if="flag=='jiatingchengyuan'"  label="手机号" prop="shoujihao">
					<el-input v-model="ruleForm.shoujihao" :readonly="ro.shoujihao" placeholder="手机号" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"width":"48%","margin":"0 0 20px 0"}' v-if="flag=='jiatingchengyuan'" label="头像" prop="touxiang">
					<file-upload
						tip="点击上传头像"
						action="file/upload"
						:limit="1"
						:multiple="false"
						:fileUrls="ruleForm.touxiang?ruleForm.touxiang:''"
						@change="jiatingchengyuantouxiangUploadChange"
					></file-upload>
				</el-form-item>
				<el-form-item :style='{"width":"48%","margin":"0 0 20px 0"}'   v-if="flag=='linshifangke'"  label="访客账号" prop="fangkezhanghao">
					<el-input v-model="ruleForm.fangkezhanghao" :readonly="ro.fangkezhanghao" placeholder="访客账号" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"width":"48%","margin":"0 0 20px 0"}'   v-if="flag=='linshifangke'"  label="访客姓名" prop="fangkexingming">
					<el-input v-model="ruleForm.fangkexingming" :readonly="ro.fangkexingming" placeholder="访客姓名" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"width":"48%","margin":"0 0 20px 0"}' v-if="flag=='linshifangke'"  label="性别" prop="xingbie">
					<el-select filterable v-model="ruleForm.xingbie" :disabled="ro.xingbie" placeholder="请选择性别">
						<el-option
							v-for="(item,index) in linshifangkexingbieOptions"
							v-bind:key="index"
							:label="item"
							:value="item">
						</el-option>
					</el-select>
				</el-form-item>
				<el-form-item :style='{"width":"48%","margin":"0 0 20px 0"}'   v-if="flag=='linshifangke'"  label="手机号" prop="shoujihao">
					<el-input v-model="ruleForm.shoujihao" :readonly="ro.shoujihao" placeholder="手机号" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"width":"48%","margin":"0 0 20px 0"}' v-if="flag=='linshifangke'"  label="设备类型" prop="shebeileixing">
					<el-select filterable v-model="ruleForm.shebeileixing" :disabled="ro.shebeileixing" placeholder="请选择设备类型">
						<el-option
							v-for="(item,index) in linshifangkeshebeileixingOptions"
							v-bind:key="index"
							:label="item"
							:value="item">
						</el-option>
					</el-select>
				</el-form-item>
				<el-form-item :style='{"width":"48%","margin":"0 0 20px 0"}' v-if="flag=='linshifangke'" label="头像" prop="touxiang">
					<file-upload
						tip="点击上传头像"
						action="file/upload"
						:limit="1"
						:multiple="false"
						:fileUrls="ruleForm.touxiang?ruleForm.touxiang:''"
						@change="linshifangketouxiangUploadChange"
					></file-upload>
				</el-form-item>
				<el-form-item :style='{"width":"48%","margin":"0 0 20px 0"}'   v-if="flag=='yunweizhichirenyuan'"  label="运维账号" prop="yunweizhanghao">
					<el-input v-model="ruleForm.yunweizhanghao" :readonly="ro.yunweizhanghao" placeholder="运维账号" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"width":"48%","margin":"0 0 20px 0"}'   v-if="flag=='yunweizhichirenyuan'"  label="运维姓名" prop="yunweixingming">
					<el-input v-model="ruleForm.yunweixingming" :readonly="ro.yunweixingming" placeholder="运维姓名" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"width":"48%","margin":"0 0 20px 0"}' v-if="flag=='yunweizhichirenyuan'"  label="性别" prop="xingbie">
					<el-select filterable v-model="ruleForm.xingbie" :disabled="ro.xingbie" placeholder="请选择性别">
						<el-option
							v-for="(item,index) in yunweizhichirenyuanxingbieOptions"
							v-bind:key="index"
							:label="item"
							:value="item">
						</el-option>
					</el-select>
				</el-form-item>
				<el-form-item :style='{"width":"48%","margin":"0 0 20px 0"}'   v-if="flag=='yunweizhichirenyuan'"  label="手机号" prop="shoujihao">
					<el-input v-model="ruleForm.shoujihao" :readonly="ro.shoujihao" placeholder="手机号" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"width":"48%","margin":"0 0 20px 0"}' v-if="flag=='yunweizhichirenyuan'" label="头像" prop="touxiang">
					<file-upload
						tip="点击上传头像"
						action="file/upload"
						:limit="1"
						:multiple="false"
						:fileUrls="ruleForm.touxiang?ruleForm.touxiang:''"
						@change="yunweizhichirenyuantouxiangUploadChange"
					></file-upload>
				</el-form-item>
				<el-form-item :style='{"width":"48%","margin":"0 0 20px 0"}'   v-if="flag=='users'"  label="用户名" prop="username">
					<el-input v-model="ruleForm.username" :readonly="ro.username" placeholder="用户名" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"width":"48%","margin":"0 0 20px 0"}' v-if="flag=='users'" label="头像" prop="image">
					<file-upload
						tip="点击上传头像"
						action="file/upload"
						:limit="1"
						:multiple="false"
						:fileUrls="ruleForm.image?ruleForm.image:''"
						@change="usersimageUploadChange"
					></file-upload>
				</el-form-item>
				<el-form-item :style='{"width":"48%","margin":"0 0 20px 0"}'   v-if="flag=='users'"  label="角色" prop="role">
					<el-input v-model="ruleForm.role" :readonly="ro.role" placeholder="角色" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"width":"100%","padding":"0","margin":"10px auto 0","justifyContent":"center","display":"flex"}'>
					<el-button class="btn3" type="primary" @click="onUpdateHandler">
						<span class="icon iconfont icon-queren15"></span>
						提交
					</el-button>
				</el-form-item>
		</el-form>
	</div>
</template>
<script>
// 校验引入
	import { 
		isIntNumer,
		isMobile,
	} from "@/utils/validate";

	export default {
		data() {
			return {
				ruleForm: {},
				ro: {},
				flag: '',
				usersFlag: false,
				jiatingchengyuanxingbieOptions: [],
				linshifangkexingbieOptions: [],
				linshifangkeshebeileixingOptions: [],
				yunweizhichirenyuanxingbieOptions: [],
			};
		},
		mounted() {
			var table = this.$storage.get("sessionTable");
			this.flag = table;
			this.$http({
				url: `${this.$storage.get("sessionTable")}/session`,
				method: "get"
			}).then(({ data }) => {
				if (data && data.code === 0) {
					if(table == 'jiatingchengyuan') {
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
					if(table == 'linshifangke') {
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
					if(table == 'yunweizhichirenyuan') {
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
					if(table == 'users') {
						this.ro = {
							username: false,
							password: false,
							image: false,
							role: false,
						}
					}

					this.ruleForm = data.data;
				} else {
					this.$message.error(data.msg);
				}
			});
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
		},
		methods: {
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
			usersimageUploadChange(fileUrls) {
				this.ruleForm.image = fileUrls;
			},
			onUpdateHandler() {
				if((!this.ruleForm.chengyuanzhanghao)&& 'jiatingchengyuan'==this.flag){
					this.$message.error('成员账号不能为空');
					return
				}
				if((!this.ruleForm.mima)&& 'jiatingchengyuan'==this.flag){
					this.$message.error('密码不能为空');
					return
				}
				if((!this.ruleForm.chengyuanxingming)&& 'jiatingchengyuan'==this.flag){
					this.$message.error('成员姓名不能为空');
					return
				}
				if((!this.ruleForm.xingbie)&& 'jiatingchengyuan'==this.flag){
					this.$message.error('性别不能为空');
					return
				}
				if((!this.ruleForm.shoujihao)&& 'jiatingchengyuan'==this.flag){
					this.$message.error('手机号不能为空');
					return
				}
				if('jiatingchengyuan' ==this.flag && this.ruleForm.shoujihao&&(!isMobile(this.ruleForm.shoujihao))){
					this.$message.error(`手机号应输入手机格式`);
					return
				}
				if(this.ruleForm.touxiang!=null) {
					this.ruleForm.touxiang = this.ruleForm.touxiang.replace(new RegExp(this.$base.url,"g"),"");
				}
				if('jiatingchengyuan' ==this.flag && this.ruleForm.status&&(!isIntNumer(this.ruleForm.status))){
					this.$message.error(`状态应输入整数`);
					return
				}
				if((!this.ruleForm.fangkezhanghao)&& 'linshifangke'==this.flag){
					this.$message.error('访客账号不能为空');
					return
				}
				if((!this.ruleForm.mima)&& 'linshifangke'==this.flag){
					this.$message.error('密码不能为空');
					return
				}
				if((!this.ruleForm.fangkexingming)&& 'linshifangke'==this.flag){
					this.$message.error('访客姓名不能为空');
					return
				}
				if((!this.ruleForm.xingbie)&& 'linshifangke'==this.flag){
					this.$message.error('性别不能为空');
					return
				}
				if((!this.ruleForm.shoujihao)&& 'linshifangke'==this.flag){
					this.$message.error('手机号不能为空');
					return
				}
				if('linshifangke' ==this.flag && this.ruleForm.shoujihao&&(!isMobile(this.ruleForm.shoujihao))){
					this.$message.error(`手机号应输入手机格式`);
					return
				}
				if(this.ruleForm.touxiang!=null) {
					this.ruleForm.touxiang = this.ruleForm.touxiang.replace(new RegExp(this.$base.url,"g"),"");
				}
				if('linshifangke' ==this.flag && this.ruleForm.status&&(!isIntNumer(this.ruleForm.status))){
					this.$message.error(`状态应输入整数`);
					return
				}
				if((!this.ruleForm.yunweizhanghao)&& 'yunweizhichirenyuan'==this.flag){
					this.$message.error('运维账号不能为空');
					return
				}
				if((!this.ruleForm.mima)&& 'yunweizhichirenyuan'==this.flag){
					this.$message.error('密码不能为空');
					return
				}
				if((!this.ruleForm.yunweixingming)&& 'yunweizhichirenyuan'==this.flag){
					this.$message.error('运维姓名不能为空');
					return
				}
				if((!this.ruleForm.xingbie)&& 'yunweizhichirenyuan'==this.flag){
					this.$message.error('性别不能为空');
					return
				}
				if((!this.ruleForm.shoujihao)&& 'yunweizhichirenyuan'==this.flag){
					this.$message.error('手机号不能为空');
					return
				}
				if('yunweizhichirenyuan' ==this.flag && this.ruleForm.shoujihao&&(!isMobile(this.ruleForm.shoujihao))){
					this.$message.error(`手机号应输入手机格式`);
					return
				}
				if(this.ruleForm.touxiang!=null) {
					this.ruleForm.touxiang = this.ruleForm.touxiang.replace(new RegExp(this.$base.url,"g"),"");
				}
				if('yunweizhichirenyuan' ==this.flag && this.ruleForm.status&&(!isIntNumer(this.ruleForm.status))){
					this.$message.error(`状态应输入整数`);
					return
				}
				if((!this.ruleForm.username)&& 'users'==this.flag){
					this.$message.error('用户名不能为空');
					return
				}
				if((!this.ruleForm.password)&& 'users'==this.flag){
					this.$message.error('密码不能为空');
					return
				}
				if(this.ruleForm.image!=null) {
					this.ruleForm.image = this.ruleForm.image.replace(new RegExp(this.$base.url,"g"),"");
				}
				this.$http({
					url: `${this.$storage.get("sessionTable")}/update`,
					method: "post",
					data: this.ruleForm
				}).then(({ data }) => {
					if (data && data.code === 0) {
							if(this.flag == 'jiatingchengyuan') {
								this.$storage.set('headportrait',this.ruleForm.touxiang)
							}
							if(this.flag == 'linshifangke') {
								this.$storage.set('headportrait',this.ruleForm.touxiang)
							}
							if(this.flag == 'yunweizhichirenyuan') {
								this.$storage.set('headportrait',this.ruleForm.touxiang)
							}
						this.$message({
							message: "修改信息成功",
							type: "success",
							duration: 1500,
							onClose: () => {
								window.location.reload();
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
	.el-date-editor.el-input {
		width: auto;
	}
	
	.add-update-preview .el-form-item /deep/ .el-form-item__label {
				padding: 0 10px 0 0;
				color: #666;
				white-space: nowrap;
				font-weight: 500;
				width: 180px;
				font-size: 16px;
				line-height: 40px;
				text-align: right;
			}
	
	.add-update-preview .el-form-item /deep/ .el-form-item__content {
		margin: 0 0 0 80px;
		display: flex;
		align-items: center;
	}
	
	.add-update-preview .el-input /deep/ .el-input__inner {
				border: 1px solid #eee;
				border-radius: 4px;
				padding: 0 12px;
				box-shadow: none;
				outline: none;
				color: #333;
				width: 100%;
				font-size: 16px;
				height: 40px;
			}
	
	.add-update-preview .el-select /deep/ .el-input__inner {
				border: 1px solid #eee;
				border-radius: 4px;
				padding: 0 10px;
				box-shadow: none;
				outline: none;
				color: #333;
				width: 100%;
				font-size: 16px;
				height: 40px;
			}
	
	.add-update-preview .el-date-editor /deep/ .el-input__inner {
				border: 1px solid #eee;
				border-radius: 4px;
				padding: 0 10px 0 30px;
				box-shadow: none;
				outline: none;
				color: #333;
				width: 100%;
				font-size: 16px;
				height: 40px;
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
	
	.add-update-preview /deep/ .el-upload-list .el-upload-list__item {
				border: 1px solid #eee;
				cursor: pointer;
				border-radius: 6px;
				color: #999;
				width: 80px;
				font-size: 26px;
				line-height: 80px;
				text-align: center;
				height: 80px;
			}
	
	.add-update-preview /deep/ .el-upload .el-icon-plus {
				border: 1px solid #eee;
				cursor: pointer;
				border-radius: 6px;
				color: #999;
				width: 80px;
				font-size: 26px;
				line-height: 80px;
				text-align: center;
				height: 80px;
			}
	
	.add-update-preview .el-textarea /deep/ .el-textarea__inner {
				border: 1px solid #eee;
				border-radius: 4px;
				padding: 12px;
				box-shadow: none;
				outline: none;
				color: #666;
				width: 100%;
				font-size: 16px;
				height: auto;
			}
	
	.add-update-preview .btn3 {
				border: 0;
				cursor: pointer;
				border-radius: 4px;
				padding: 0 24px;
				margin: 4px;
				outline: none;
				color: #fff;
				background: #1678ff80;
				width: auto;
				font-size: 16px;
				min-width: 110px;
				height: 40px;
				.iconfont {
						margin: 0 2px;
						color: #fff;
						display: none;
						font-size: 16px;
						height: 40px;
					}
	}
	
	.add-update-preview .btn3:hover {
				opacity: 0.8;
			}
	.editor>.avatar-uploader {
		line-height: 0;
		height: 0;
	}
</style>
