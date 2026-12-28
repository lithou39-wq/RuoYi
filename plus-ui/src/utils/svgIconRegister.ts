/**
 * 客户端级纯净版 SVG 图标组装器 (终极适配版)
 * 解决 viewBox 缺失导致的图标偏移、残缺、扇形化问题
 */
export function registerSvgIcons() {
  const svgModules = import.meta.glob('../assets/icons/svg/**/*.svg', { 
    query: '?raw', 
    import: 'default', 
    eager: true 
  });
  
  let symbols = '';
  let count = 0;
  
  for (const path in svgModules) {
    const rawContent = svgModules[path] as string;
    
    const nameMatch = path.match(/\/([^/]+)\.svg$/);
    const name = nameMatch ? nameMatch[1] : '';
    if (!name) continue;

    // 1. 提取 <svg> 标签内的所有内容
    const svgRegex = /<svg([^>]*?)>([\s\S]*?)<\/svg>/i;
    const match = rawContent.match(svgRegex);
    
    if (match) {
      const attrs = match[1];
      const innerContent = match[2];
      
      // 2. 强力提取 viewBox (兼容单双引号)
      const viewBoxMatch = attrs.match(/viewBox=['"]([^'"]+)['"]/i);
      let viewBoxAttr = viewBoxMatch ? `viewBox="${viewBoxMatch[1]}"` : '';
      
      // 3. 如果缺失 viewBox，尝试通过 width/height 合成
      if (!viewBoxAttr) {
        const wMatch = attrs.match(/width=['"]([^'"]+)['"]/i);
        const hMatch = attrs.match(/height=['"]([^'"]+)['"]/i);
        if (wMatch && hMatch) {
          // 清除非数字字符（比如 px）
          const w = wMatch[1].replace('px', '');
          const h = hMatch[1].replace('px', '');
          viewBoxAttr = `viewBox="0 0 ${w} ${h}"`;
        }
      }
      
      // 4. 组装成 symbol，强制移除 symbol 内部可能存在的 width/height 干扰
      symbols += `<symbol id="icon-${name}" ${viewBoxAttr}>${innerContent.replace(/width=['"]([^'"]+)['"]/gi, '').replace(/height=['"]([^'"]+)['"]/gi, '')}</symbol>\n`;
      count++;
    }
  }

  const svgDiv = document.createElement('div');
  svgDiv.id = '__CUSTOM_SVG_SPRITE__';
  svgDiv.setAttribute('aria-hidden', 'true');
  svgDiv.style.cssText = 'position:absolute;width:0;height:0;overflow:hidden;';
  svgDiv.innerHTML = `<svg xmlns="http://www.w3.org/2000/svg">${symbols}</svg>`;
  
  const existing = document.getElementById('__CUSTOM_SVG_SPRITE__');
  if (existing) existing.remove();
  
  document.body.insertBefore(svgDiv, document.body.firstChild);
  console.log(`[SvgRegister] 成功注册并优化 ${count} 个图标`);
}
