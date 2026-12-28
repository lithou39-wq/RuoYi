import fs from 'fs';
import path from 'path';
import { type Plugin } from 'vite';

/**
 * 极简单行破解版 SVG 图标注入插件
 * 通过强制换行，彻底粉碎导致 Vite 7+ V8引擎正则溢出的巨型单行字符串陷阱
 */
export default (): Plugin => {
  const iconDir = path.resolve(process.cwd(), 'src/assets/icons/svg');
  const virtualModuleId = 'virtual:svg-icons-register';
  const resolvedVirtualModuleId = '\0' + virtualModuleId;

  return {
    name: 'vite:custom-svg-icons',
    resolveId(id) {
      if (id === virtualModuleId) {
        return resolvedVirtualModuleId;
      }
    },
    load(id) {
      if (id === resolvedVirtualModuleId) {
        return '/* SVG icon register mocked to avoid js scanning overflow */';
      }
    },
    transformIndexHtml(html) {
      let symbols = '';
      try {
        const files = fs.readdirSync(iconDir).filter(f => f.endsWith('.svg'));

        files.forEach(file => {
          const name = file.replace('.svg', '');
          let content = fs.readFileSync(path.join(iconDir, file), 'utf-8');
          
          // 剔除不需要的标记
          content = content
            .replace(/<\?xml.+\?>/g, '')
            .replace(/<!DOCTYPE.+?>/g, '');

          // 核心：强制给所有闭合的尖括号后面加换行符！阻断正则回溯灾难！
          content = content.replace(/>/g, '>\n');
            
          content = content
            .replace(/<svg([^>]+)>/, (_match, p1) => `<symbol id="icon-${name}" ${p1}>\n`)
            .replace('</svg>', '</symbol>\n');
          
          symbols += content + '\n\n';
        });
      } catch (e) {
        console.error('[SVG Plugin]', e);
      }

      // 用多个换行符展开整个雪碧图
      const svgSprite = `\n<svg xmlns="http://www.w3.org/2000/svg" style="display:none;" id="__CUSTOM_SVG_SPRITE__">\n${symbols}\n</svg>\n`;

      return html.replace('<body>', `<body>\n${svgSprite}`);
    }
  };
};
