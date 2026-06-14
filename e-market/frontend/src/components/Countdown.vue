<!--
  促销倒计时组件 —— 根据促销截止时间实时显示剩余天数/时/分/秒

  Props:
    endTime: String (required) - 促销截止时间, ISO 8601 格式如 "2024-12-31T23:59:59"

  实现:
    - 每 1 秒更新当前时间, 计算与截止时间的差值
    - 使用 computed 计算天/时/分/秒, 自动响应式更新
    - 差值 ≤ 0 时显示 0天0时0分0秒
    - 组件卸载时清理定时器, 防止内存泄漏
-->
<template>
  <div class="countdown">
    <span class="countdown-label">距促销结束:</span>
    <span class="countdown-time">
      <span class="time-block">{{ days }}</span>天
      <span class="time-block">{{ hours }}</span>时
      <span class="time-block">{{ minutes }}</span>分
      <span class="time-block">{{ seconds }}</span>秒
    </span>
  </div>
</template>

<script>
import { ref, computed, onMounted, onUnmounted } from 'vue'

export default {
  name: 'Countdown',
  props: {
    endTime: {
      type: String,
      required: true
    }
  },
  setup(props) {
    // 当前时间戳 (毫秒), 每1秒更新触发重算
    const now = ref(Date.now())
    let timer = null

    // 促销截止时间戳 (毫秒)
    const end = computed(() => new Date(props.endTime).getTime())
    // 剩余毫秒数 (最小为0, 不会出现负数)
    const diff = computed(() => Math.max(0, end.value - now.value))

    // 四大时间单位: 天 / 时 / 分 / 秒 (均为整数)
    const days = computed(() => Math.floor(diff.value / (1000 * 60 * 60 * 24)))
    const hours = computed(() => Math.floor((diff.value % (1000 * 60 * 60 * 24)) / (1000 * 60 * 60)))
    const minutes = computed(() => Math.floor((diff.value % (1000 * 60 * 60)) / (1000 * 60)))
    const seconds = computed(() => Math.floor((diff.value % (1000 * 60)) / 1000))

    // 组件挂载时启动定时器: 每秒更新当前时间
    onMounted(() => {
      timer = setInterval(() => {
        now.value = Date.now()
      }, 1000)
    })

    // 组件卸载时清除定时器, 防止内存泄漏
    onUnmounted(() => {
      if (timer) clearInterval(timer)
    })

    return { days, hours, minutes, seconds }
  }
}
</script>

<style scoped>
.countdown {
  margin: 12px 0;
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 14px;
  color: #666;
}

.countdown-label {
  color: #e74c3c;
  font-weight: 500;
}

.countdown-time {
  font-weight: bold;
  color: #333;
}

/* 时/分/秒的数字块: 黑底白字, 圆角小方块 */
.time-block {
  display: inline-block;
  background: #333;
  color: white;
  padding: 2px 6px;
  border-radius: 4px;
  font-size: 13px;
  margin: 0 2px;
}
</style>
