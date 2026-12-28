<template>
  <div class="signature-input-container">
    <!-- 签名预览区域 -->
    <div
      class="signature-preview"
      :class="{ 'is-disabled': disabled }"
      :style="{ width: boxWidth, height: boxHeight }"
      @click="!disabled && handleOpen()"
    >
      <template v-if="modelValue">
        <el-image :src="modelValue" fit="contain" class="signed-image" />
        <div class="mask">
          <el-icon><Edit /></el-icon>
          <span>重新签名</span>
        </div>
      </template>
      <div v-else class="placeholder">
        <el-icon><EditPen /></el-icon>
        <p>点击此处进行电子签名</p>
      </div>
    </div>

    <!-- 底部操作按钮（可选展示） -->
    <div v-if="modelValue && showAction" class="action-bar">
      <el-button type="primary" link icon="Refresh" :disabled="disabled" @click="handleOpen">重签</el-button>
      <el-button type="danger" link icon="Delete" :disabled="disabled" @click="handleClear">清除</el-button>
    </div>

    <!-- 引用刚才封装的弹窗组件 -->
    <SignatureDialog
      v-model="dialogVisible"
      :title="title"
      :quality="quality"
      @confirm="onConfirm"
    />
  </div>
</template>

<script setup name="SignatureInput">
import { ref } from 'vue'
import SignatureDialog from './SignatureDialog.vue'

const props = defineProps({
  // 绑定的图片 Base64 或 URL
  modelValue: {
    type: String,
    default: ''
  },
  title: {
    type: String,
    default: '电子签名确认'
  },
  boxWidth: {
    type: String,
    default: '240px'
  },
  boxHeight: {
    type: String,
    default: '120px'
  },
  showAction: {
     type: Boolean,
     default: true
  },
  quality: {
    type: Number,
    default: 0.6
  },
  disabled: {
    type: Boolean,
    default: false
  }
})

const emit = defineEmits(['update:modelValue', 'change'])

const dialogVisible = ref(false)

const handleOpen = () => {
  if (props.disabled) return;
  dialogVisible.value = true
}

const handleClear = () => {
  if (props.disabled) return;
  emit('update:modelValue', '')
  emit('change', '')
}

const onConfirm = (base64) => {
  emit('update:modelValue', base64)
  emit('change', base64)
}
</script>

<style scoped lang="scss">
.signature-input-container {
  display: inline-block;
  vertical-align: top;

  .signature-preview {
    position: relative;
    border: 1px dashed var(--el-border-color-darker);
    border-radius: 4px;
    background-color: var(--el-fill-color-extra-light);
    cursor: pointer;
    transition: all 0.3s;
    overflow: hidden;
    display: flex;
    align-items: center;
    justify-content: center;

    &:hover {
      border-color: var(--el-color-primary);
      .mask {
        opacity: 1;
      }
    }

    &.is-disabled {
      cursor: not-allowed;
      opacity: 0.8;

      .mask {
        display: none;
      }

      &:hover {
        border-color: inherit;
      }
    }

    .signed-image {
      width: 90%;
      height: 90%;
    }

    .placeholder {
      text-align: center;
      color: var(--el-text-color-placeholder);
      .el-icon {
        font-size: 28px;
        margin-bottom: 8px;
      }
      p {
        font-size: 12px;
        margin: 0;
      }
    }

    .mask {
      position: absolute;
      inset: 0;
      background-color: rgba(0, 0, 0, 0.4);
      color: #fff;
      display: flex;
      flex-direction: column;
      align-items: center;
      justify-content: center;
      opacity: 0;
      transition: opacity 0.3s;
      gap: 6px;
      font-size: 13px;
    }
  }

  .action-bar {
    margin-top: 8px;
    display: flex;
    justify-content: center;
    gap: 15px;
  }
}
</style>
