export function formatTime(time) {
  if (!time) return ''
  return new Date(time).toLocaleString('zh-CN')
}
