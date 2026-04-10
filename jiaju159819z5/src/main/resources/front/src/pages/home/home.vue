<template>
	<div class="home-preview">




		<!-- 特价商品 -->
		<div id="animate_listshebeixinxi" class="lists animate__animated">
			<div class="list_title_box">
				<span class="list_title">设备信息展示</span>
				<span class="list_subhead">{{'shebeixinxi'.toUpperCase()}} SHOW</span>
			</div>
			<!-- 样式二 -->
			<div class="list list2 index-pv1">
				<div v-for="(item,index) in shebeixinxiList" class="list-item animation-box" :key="index" @click="toDetail('shebeixinxiDetail', item)">
					<img v-if="preHttp(item.shebeitupian)&&preHttp2(item.shebeitupian)" :src="item.shebeitupian" alt="" />
					<img v-else-if="preHttp(item.shebeitupian)" :src="item.shebeitupian.split(',')[0]" alt="" />
					<img v-else :src="baseUrl + (item.shebeitupian?item.shebeitupian.split(',')[0]:'')" alt="" />
					<div class="item-info">
						<div class="name line1">{{item.shebeimingcheng}}</div>
						<div class="name line1">{{item.shebeileixing}}</div>
						<div class="time_item">
							<span class="icon iconfont icon-shijian21"></span>
							<span class="label">发布时间：</span>
							<span class="text">{{item.addtime.split(' ')[0]}}</span>
						</div>
					</div>
				</div>
			</div>
			<div class="moreBtn" @click="moreBtn('shebeixinxi')">
				<span class="text">更多 ></span>
				<i class="icon iconfont "></i>
			</div>
	

		</div>
		<!-- 特价商品 -->
	</div>
</template>

<script>
import 'animate.css'
import Swiper from "swiper";

	export default {
		//数据集合
		data() {
			return {
				baseUrl: '',
				newsList: [],

				shebeixinxiList: [],




			}
		},
		created() {
			this.baseUrl = this.$config.baseUrl;
			this.getList();
		},
		mounted() {
			window.addEventListener('scroll', this.handleScroll)
			setTimeout(()=>{
				this.handleScroll()
			},100)
			
			this.swiperChanges()
		},
		beforeDestroy() {
			window.removeEventListener('scroll', this.handleScroll)
		},
		computed: {
			username() {
				return localStorage.getItem('username')
			}
		},
		//方法集合
		methods: {
			swiperChanges() {
				setTimeout(()=>{
				},750)
			},


			handleScroll() {
				let arr = [
					{id:'about',css:'animate__'},
					{id:'system',css:'animate__'},
					{id:'animate_listshebeixinxi',css:'animate__'},
				]
			
				for (let i in arr) {
					let doc = document.getElementById(arr[i].id)
					if (doc) {
						let top = doc.offsetTop
						let win_top = window.innerHeight + window.pageYOffset
						// console.log(top,win_top)
						if (win_top > top && doc.classList.value.indexOf(arr[i].css) < 0) {
							// console.log(doc)
							doc.classList.add(arr[i].css)
						}
					}
				}
			},
			preHttp(str) {
				return str && str.substr(0,4)=='http';
			},
			preHttp2(str) {
				return str && str.split(',w').length>1;
			},
			getList() {
				let autoSortUrl = "";
				let data = {}
			
				data = {
					page: 1,
					limit: 9,
				}

				this.$http.get('shebeixinxi/list', {params: data}).then(res => {
					if (res.data.code == 0) {
						this.shebeixinxiList = res.data.data.list;
					}
				});
			},
			toDetail(path, item) {
				this.$router.push({path: '/index/' + path, query: {id: item.id, storeupType: 1}});
			},
			moreBtn(path) {
				this.$router.push({path: '/index/' + path});
			}
		}
	}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	.home-preview {
		padding: 0 calc((100% - 1200px)/2);
		margin: 0 auto;
		background: #f3f3f3;
		display: flex;
		width: 100%;
		justify-content: space-between;
		flex-wrap: wrap;
		.lists {
			padding: 0;
			margin: 20px 0 20px -10px;
			background: url(http://codegen.caihongy.cn/20250830/6882031700a647ab8aa4041b2d6ec48e.png) repeat-y left top,#fff;
			width: calc(100% + 20px);
			position: relative;
			order: 4;
			.list_title_box {
				padding: 0;
				margin: 0;
				background: url(http://codegen.caihongy.cn/20250830/a75bca800f2f4a3a969d84066da2e565.png) no-repeat left center / auto 100%;
				width: 100%;
				height: 69px;
				.list_title {
					padding: 0 0 0 20px;
					color: #222;
					font-weight: 600;
					width: auto;
					font-size: 22px;
					border-color: #1d8f7a;
					border-width: 0 0 0 0px;
					line-height: 60px;
					border-style: solid;
				}
				.list_subhead {
					margin: 0 0 10px;
					color: #999;
					display: none;
					width: 100%;
					font-size: 20px;
					line-height: 36px;
					text-align: center;
				}
			}
			.index-pv1 .animation-box {
				transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
				z-index: initial;
			}
			
			.index-pv1 .animation-box:hover {
				transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
				-webkit-perspective: 1000px;
				perspective: 1000px;
				transition: 0.3s;
				z-index: 1;
			}
			
			.index-pv1 .animation-box img {
				transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			}
			
			.index-pv1 .animation-box img:hover {
				transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
				-webkit-perspective: 1000px;
				perspective: 1000px;
				transition: 0.3s;
			}
			.list2 {
				border: 0px solid #eee;
				padding: 10px 10px 0 20px;
				box-shadow: 4px 4px 4px 0 rgba(0,0,0,.03);
				margin: 0;
				color: #8c98a4;
				background: none;
				display: flex;
				width: 100%;
				font-size: 14px;
				flex-wrap: wrap;
				height: auto;
				.list-item {
					cursor: pointer;
					margin: 0 10px 20px;
					background: #fff;
					display: flex;
					width: calc(33.33% - 20px);
					justify-content: space-between;
					position: relative;
					flex-wrap: wrap;
					height: auto;
					img {
						margin: 0 0 5px 0;
						object-fit: cover;
						display: inline-block;
						width: 110px;
						height: 110px;
					}
					.item-info {
						padding: 0 10px;
						overflow: hidden;
						align-content: center;
						flex: 1;
						display: flex;
						width: calc(100% - 120px);
						align-items: center;
						flex-wrap: wrap;
						height: auto;
						.name {
							padding: 0;
							overflow: hidden;
							color: #333;
							white-space: nowrap;
							font-weight: 500;
							width: 100%;
							font-size: 15px;
							line-height: 24px;
							text-overflow: ellipsis;
						}
						.price {
							padding: 0;
							color: #f00;
							width: 100%;
							font-size: 16px;
							line-height: 2;
						}
						.time_item {
							padding: 0 10px 0 0;
							.icon {
								margin: 0 2px 0 0;
								line-height: 1.5;
							}
							.label {
								display: none;
								line-height: 1.5;
							}
							.text {
								line-height: 1.5;
							}
						}
						.publisher_item {
							padding: 0 10px 0 0;
							.icon {
								margin: 0 2px 0 0;
								line-height: 1.5;
							}
							.label {
								display: none;
								line-height: 1.5;
							}
							.text {
								line-height: 1.5;
							}
						}
						.like_item {
							padding: 0 10px 0 0;
							.icon {
								margin: 0 2px 0 0;
								line-height: 1.5;
							}
							.label {
								display: none;
								line-height: 1.5;
							}
							.text {
								line-height: 1.5;
							}
						}
						.collect_item {
							padding: 0 10px 0 0;
							.icon {
								margin: 0 2px 0 0;
								line-height: 1.5;
							}
							.label {
								display: none;
								line-height: 1.5;
							}
							.text {
								line-height: 1.5;
							}
						}
						.view_item {
							padding: 0 10px 0 0;
							.icon {
								margin: 0 2px 0 0;
								line-height: 1.5;
							}
							.label {
								display: none;
								line-height: 1.5;
							}
							.text {
								line-height: 1.5;
							}
						}
					}
				}
			}
			.moreBtn {
				cursor: pointer;
				margin: 0;
				top: 20px;
				background: none;
				display: block;
				line-height: 24px;
				position: absolute;
				right: 10px;
				.text {
					color: #999;
					font-size: 15px;
				}
				.icon {
					color: #000;
					background: url(http://codegen.caihongy.cn/20250723/f55723c8f503443d88340b22c03f412a.png) no-repeat center center;
					display: none;
					width: 23px;
					font-size: 14px;
					height: 7px;
				}
			}
		}
	}
</style>
