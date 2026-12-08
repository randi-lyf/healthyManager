<template>
  <div>
    <!-- 侧边栏 -->
    <aside class="layout-sidebar sidebar" :class="{ collapsed: isCollapsed }">
      <!-- logo -->
      <div class="layout-logo">
        <div class="sidebar-logo">
          <h1 v-if="!isCollapsed" class="font-display">Healthy<span>Diet</span></h1>
          <el-icon v-else class="logo-icon">
            <Sunny />
          </el-icon>
        </div>

      </div>
      <!-- 用户卡片 -->
      <div class="sidebar-user" v-if="!isCollapsed">
        <el-avatar src="http://localhost:5173/uploads/301fff0fd5cb4eea8856994e63caa2d6.jpg" :size="32" />
        <div class="sidebar-user-info">
          <div class="sidebar-user-name">系统管理员</div>
          <div class="sidebar-user-role">管理员</div>
        </div>
      </div>
      <!-- 导航菜单 -->
      <!-- route.path 与每个菜单的index匹配，显示高亮，点击菜单切换高亮 -->
      <el-menu :default-active="route.path" class="el-menu-vertical-demo" :collapse="isCollapsed">
        <template v-for="menu in filteredMenus" :key="menu.id">
          <!-- 没有子菜单的菜单 -->
          <el-menu-item v-if="!menu.children || menu.children.length === 0" :index="menu.path">
            <!-- 图标 动态选择组件-->
            <el-icon>
              <component :is="menu.icon" />
            </el-icon>
            <span>{{ menu.menuName }}</span>
          </el-menu-item>
          <!-- 有子菜单的菜单 -->
          <el-sub-menu v-else :index="menu.path">
            <!-- #title 具名插槽，用于自定义子菜单的标题 -->
            <!-- el-menu-item 是菜单选项（叶子节点），必须放在 默认插槽（下拉列表里）；
          #title 插槽是菜单标题（触发器），只能放展示型元素（文字、图标、徽标）。 -->
            <template #title>
              <el-icon>
                <component :is="menu.icon" />
              </el-icon>
              <span>{{ menu.menuName }}</span>
            </template>
            <el-menu-item v-for="child in menu.children" :key="child.id" :index="menu.path">
              <span>{{ menu.menuName }}</span>
            </el-menu-item>
          </el-sub-menu>
        </template>
      </el-menu>
      <!-- 侧边栏折叠按钮 收起菜单 -->
      <div class="siderbar-footer">
        <div class="sidebar-collapse-btn" @click="toggleCollapse">
          <!-- <Fold />收起图标 <Expand />展开图标  -->
          <el-icon>
            <Fold v-if="!isCollapsed" />
            <Expand v-else />
          </el-icon>
          <span v-if="!isCollapsed">收起菜单</span>
        </div>
      </div>
    </aside>
    <!-- 右侧主体 -->
    <div class="layout-main">
      <!-- 头部 -->
      <header class="layout-header">
        <!-- 左侧面包屑 -->
        <div class="header-left">
          <el-breadcrumb separator="/">
            <el-breadcrumb-item v-for="item in breadcrumbs" :key="item.path">
              {{ item.title }}
            </el-breadcrumb-item>
          </el-breadcrumb>
        </div>
        <!-- 收起菜单自适应 -->
        <div class="header-right" :class="{ collapsed: isCollapsed }">
          <el-dropdown @command="handleCommand">
            <span class="user-trigger">
              <el-avatar src="http://localhost:5173/uploads/301fff0fd5cb4eea8856994e63caa2d6.jpg" :size="32" />
              <span class="user-name">系统管理员</span>
              <!-- 向下箭头 -->
              <el-icon>
                <ArrowDown />
              </el-icon>
            </span>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item command="profile">
                  <el-icon>
                    <User />
                  </el-icon>
                  <span>个人中心</span>
                </el-dropdown-item>
                <el-dropdown-item command="logout">
                  <el-icon>
                    <SwitchButton />
                  </el-icon>
                  <span>退出登录</span>
                </el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
      </header>
      <!-- 主体内容 -->
      <!-- 语义化标签 -->
      <main class="layout-content">
        <router-view v-slot="{ Component }">
          <transition name="slide-fade" mode="out-in">
            <component :is="Component" />
          </transition>
        </router-view>
      </main>
    </div>

  </div>
</template>

<script setup>
import { ref } from 'vue';
//引入菜单数据
import defaultMenus from '@/data/menuData.js';
import { Sunny, SwitchButton } from '@element-plus/icons-vue';
import { useRoute } from 'vue-router';
//获取当前路由对象
const route = useRoute();
//获取面包屑需要的路由数据
const breadcrumbs = computed(() => {
  // 打印路由对象
  // console.log(route);
  // const arr = route.matched.filter(item => item.meta.title)
  // console.log(arr,'arr')
  // //只需要path 和 title，重新组装数据
  // arr.map(item => {
  // return {
  //   path: item.path,
  //   title: item.meta.title
  // }
  // })
  //简写
  return route.matched.filter(item => item.meta.title).map(item => ({
    path: item.path,
    title: item.meta.title
  }))
})

const isCollapsed = ref(false);

//要显示到页面上用计算属性进行一个缓存
const filteredMenus = computed(() => defaultMenus)

// 切换侧边栏折叠状态
const toggleCollapse = () => {
  isCollapsed.value = !isCollapsed.value;
}
// 处理管理员下拉菜单点击事件
const handleCommand = (command) => {
  console.log(command)
}

</script>

<style scoped>
.sidebar-user {
  display: flex;
  align-items: center;
  gap: 10px;
  padding: 14px 18px;
  margin: 4px 10px 8px;
  background: rgba(255, 255, 255, 0.03);
  border-radius: var(--r-md);
  border: 1px solid rgba(255, 255, 255, 0.04);
  position: relative;
  z-index: 1;
}

.sidebar-user-info {
  display: flex;
  flex-direction: column;
  overflow: hidden;
}

.sidebar-user-name {
  font-size: 13px;
  font-weight: 600;
  color: rgba(250, 249, 246, 0.8);
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.sidebar-user-role {
  font-size: 11px;
  color: rgba(250, 249, 246, 0.3);
  letter-spacing: 0.04em;
}

/* Sidebar footer */
.sidebar-footer {
  padding: 12px 10px;
  border-top: 1px solid rgba(255, 255, 255, 0.04);
  position: relative;
  z-index: 1;
  flex-shrink: 0;
}

.sidebar-collapse-btn {
  display: flex;
  align-items: center;
  gap: 10px;
  padding: 10px 14px;
  border-radius: var(--r-md);
  cursor: pointer;
  font-size: 13px;
  color: rgba(250, 249, 246, 0.35);
  transition: all var(--dur-fast) ease;
}

.sidebar-collapse-btn:hover {
  background: rgba(255, 255, 255, 0.04);
  color: rgba(250, 249, 246, 0.6);
}

.sidebar-collapse-btn .el-icon {
  font-size: 16px;
}

/* Header action buttons */
.header-action-btn {
  font-size: 18px;
  color: var(--text-muted);
  cursor: pointer;
  padding: 6px;
  border-radius: var(--r-sm);
  transition: all var(--dur-fast) ease;
}

.header-action-btn:hover {
  color: var(--primary);
  background: var(--c-forest-50);
}

/* User trigger */
.user-trigger {
  display: flex;
  align-items: center;
  gap: 10px;
  cursor: pointer;
  padding: 4px 10px;
  border-radius: var(--r-md);
  transition: background var(--dur-fast) ease;
}

.user-trigger:hover {
  background: var(--c-forest-50);
}

.user-name {
  font-size: 14px;
  font-weight: 600;
  color: var(--text-primary);
}
</style>