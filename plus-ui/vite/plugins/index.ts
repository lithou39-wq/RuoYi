import vue from '@vitejs/plugin-vue';
import vueDevTools from 'vite-plugin-vue-devtools';
import cesium from 'vite-plugin-cesium';

import createUnoCss from './unocss';
import createAutoImport from './auto-import';
import createComponents from './components';
import createIcons from './icons';
import createSvgIconsPlugin from './svg-icon';
import createCompression from './compression';
import createSetupExtend from './setup-extend';
import path from 'path';
import zipPack from 'vite-plugin-zip-pack';
import fs from 'fs';

export default (viteEnv: any, isBuild = false): [] => {
  const vitePlugins: any = [];
  vitePlugins.push(cesium());
  vitePlugins.push(vue());
  if (!isBuild) {
    vitePlugins.push(vueDevTools());
  }
  vitePlugins.push(createUnoCss());
  vitePlugins.push(createAutoImport(path));
  vitePlugins.push(createComponents(path));
  vitePlugins.push(createCompression(viteEnv));
  vitePlugins.push(createIcons());
  vitePlugins.push(createSetupExtend());
  
  if (isBuild) {
    // 打包前清除上一次的打包文件，包括 ruoyi-admin 文件夹和所有 ruoyi-admin-*.zip
    if (fs.existsSync('ruoyi-admin')) {
      try {
        fs.rmSync('ruoyi-admin', { recursive: true, force: true });
        console.log('Successfully cleared old "ruoyi-admin" folder.');
      } catch (err) {
        console.error('Failed to clear old "ruoyi-admin" folder:', err);
      }
    }
    
    try {
      const files = fs.readdirSync('./');
      files.forEach(file => {
        if (file.startsWith('ruoyi-admin') && file.endsWith('.zip')) {
          fs.unlinkSync(file);
          console.log(`Successfully cleared old zip file: ${file}`);
        }
      });
    } catch (err) {
      console.error('Failed to clear old zip files:', err);
    }

    const d = new Date();
    const year = d.getFullYear();
    const month = String(d.getMonth() + 1).padStart(2, '0');
    const date = String(d.getDate()).padStart(2, '0');
    const hours = String(d.getHours()).padStart(2, '0');
    const minutes = String(d.getMinutes()).padStart(2, '0');
    const seconds = String(d.getSeconds()).padStart(2, '0');
    const timestamp = `${year}${month}${date}${hours}${minutes}${seconds}`;

    vitePlugins.push(
      zipPack({
        inDir: 'ruoyi-admin',
        outDir: './',
        outFileName: `ruoyi-admin-${timestamp}.zip`,
        pathPrefix: 'ruoyi-admin'
      })
    );
  }
  
  return vitePlugins;
};
