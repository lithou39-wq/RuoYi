<template>
  <el-dialog
    v-model="visible"
    :title="title"
    :width="width"
    append-to-body
    :close-on-click-modal="false"
    destroy-on-close
    @close="handleClose"
  >
    <div class="signature-wrapper">
      <div class="toolbar">
        <el-button-group>
          <el-button type="danger" plain icon="Delete" @click="handleReset">重写</el-button>
        </el-button-group>
        <div class="tips">请在下方区域书写您的签名</div>
      </div>
      
      <div class="canvas-box">
        <vue-esign
          ref="esignRef"
          :width="800"
          :height="400"
          :isClearBg="true"
          :lineWidth="lineWidth"
          :lineColor="lineColor"
          :isCrop="isCrop"
        />
      </div>
    </div>

    <template #footer>
      <div class="dialog-footer">
        <el-button @click="visible = false">取 消</el-button>
        <el-button type="primary" :loading="loading" @click="handleConfirm">确认保存</el-button>
      </div>
    </template>
  </el-dialog>
</template>

<script setup name="Signature">
import vueEsign from 'vue-esign'
import { ref, watch } from 'vue'
import { ElMessage } from 'element-plus'

const props = defineProps({
  modelValue: {
    type: Boolean,
    default: false
  },
  title: {
    type: String,
    default: '电子签名'
  },
  width: {
    type: String,
    default: '850px'
  },
  lineWidth: {
    type: Number,
    default: 6
  },
  lineColor: {
    type: String,
    default: '#000000'
  },
  isCrop: {
    type: Boolean,
    default: true
  },
  // 压缩质量 0-1
  quality: {
    type: Number,
    default: 0.6
  }
})

const emit = defineEmits(['update:modelValue', 'confirm'])

const visible = ref(false)
const loading = ref(false)
const esignRef = ref(null)

// 同步弹窗状态
watch(() => props.modelValue, (val) => {
  visible.value = val
})

watch(visible, (val) => {
  emit('update:modelValue', val)
})

// 重置画布
const handleReset = () => {
  esignRef.value.reset()
}

// 确认保存
const handleConfirm = () => {
  esignRef.value.generate({
    format: 'image/png',
    quality: props.quality
  }).then(res => {
    loading.value = true
    // res 为压缩后的 base64
    emit('confirm', res)
    visible.value = false
    loading.value = false
  }).catch(() => {
    ElMessage.warning('检测到画布无任何笔迹，请先签名')
  })
}

const handleClose = () => {
  handleReset()
}
</script>

<style scoped lang="scss">
.signature-wrapper {
  border: 1px solid var(--el-border-color-lighter);
  border-radius: 8px;
  overflow: hidden;
  background-color: var(--el-fill-color-blank);

  .toolbar {
    display: flex;
    justify-content: space-between;
    align-items: center;
    padding: 10px 15px;
    background-color: var(--el-fill-color-light);
    border-bottom: 1px solid var(--el-border-color-lighter);

    .tips {
      font-size: 13px;
      color: var(--el-text-color-secondary);
    }
  }

  .canvas-box {
    background-color: #fff;
    cursor: crosshair;
    display: flex;
    justify-content: center;
    
    /* 确保 canvas 在弹窗中居中且可控 */
    :deep(canvas) {
      max-width: 100%;
      height: auto !important;
    }
  }
}
</style>
