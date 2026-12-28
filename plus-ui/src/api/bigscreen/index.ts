import request from '@/utils/request';
import { AxiosPromise } from 'axios';

/**
 * 企业统计
 * @returns {*}
 */
export const getEnterpriseTypeCount = (): AxiosPromise<any> => {
  return request({
    url: '/dp/statistics/enterpriseTypeCount',
    method: 'get',
  });
};
/**
 * 资质过期统计
 * @returns {*}
 */
export const getQualificationExpireCount = (): AxiosPromise<any> => {
  return request({
    url: '/dp/statistics/qualificationExpireCount',
    method: 'get',
  });
};
/**
 * 双重预防信息
 * @returns {*}
 */
export const getDualPrevention = (): AxiosPromise<any> => {
  return request({
    url: '/dp/statistics/dualPrevention',
    method: 'get',
  });
};
/**
 * 重大危险源统计
 * @returns {*}
 */
export const getMajorHazard = (): AxiosPromise<any> => {
  return request({
    url: '/dp/statistics/majorHazard',
    method: 'get',
  });
};
/**
 * 作业票统计
 * @returns {*}
 */
export const getWorkTicket = (): AxiosPromise<any> => {
  return request({
    url: '/dp/statistics/workTicket',
    method: 'get',
  });
};
/**
 * 在线监控统计
 * @returns {*}
 */
export const getOnlineMonitor = (): AxiosPromise<any> => {
  return request({
    url: '/dp/statistics/onlineMonitor',
    method: 'get',
  });
};
/**
 * 重点监管化学品统计
 * @returns {*}
 */
export const getKeyChemicals = (): AxiosPromise<any> => {
  return request({
    url: '/dp/statistics/keyChemicals',
    method: 'get',
  });
};
/**
 * 重点监管工艺统计
 * @returns {*}
 */
export const getKeyProcess = (): AxiosPromise<any> => {
  return request({
    url: '/dp/statistics/keyProcess',
    method: 'get',
  });
};
/**
 * 装置大检修统计
 * @returns {*}
 */
export const getEquipmentOverhaul = (): AxiosPromise<any> => {
  return request({
    url: '/dp/statistics/equipmentOverhaul',
    method: 'get',
  });
};
/**
 * 安全生产行政许可统计
 * @returns {*}
 */
export const getSafetyPermit = (): AxiosPromise<any> => {
  return request({
    url: '/dp/statistics/safetyPermit',
    method: 'get',
  });
};
/**
 * 承诺统计
 * @returns {*}
 */
export const getPromiseStat = (): AxiosPromise<any> => {
  return request({
    url: '/dp/statistics/promiseStat',
    method: 'get',
  });
};
/**
 * 定位最新数据10分钟内的人员最新数据
 * @returns {*}
 */
export const getLatestPersonLocation = (): AxiosPromise<any> => {
  return request({
    url: '/dp/statistics/latestPersonLocation',
    method: 'get',
  });
};
/**
 * 进行中的作业
 * @returns {*}
 */
export const getOngoingVTikt = (): AxiosPromise<any> => {
  return request({
    url: '/dp/statistics/ongoingVTikt',
    method: 'get',
  });
};
/**
 * 进行中的隐患信息
 * @returns {*}
 */
export const getOngoingDanger = (): AxiosPromise<any> => {
  return request({
    url: '/dp/statistics/ongoingDanger',
    method: 'get',
  });
};
/**
 * 园区人员统计
 * @returns {*}
 */
export const getParkPersonnel = (): AxiosPromise<any> => {
  return request({
    url: '/dp/statistics/parkPersonnel',
    method: 'get',
  });
};
/**
 * 设备统计
 * @returns {*}
 */
export const getEquipmentStat = (): AxiosPromise<any> => {
  return request({
    url: '/dp/statistics/equipmentStat',
    method: 'get',
  });
};
/**
 * 重大危险源下探
 * @returns {*}
 */
export const getMajorHazardDrillDown = (): AxiosPromise<any> => {
  return request({
    url: '/dp/statistics/majorHazardDrillDown',
    method: 'get',
  });
};
/**
 * 重大危险源三类人完成率
 * @returns {*}
 */
export const getMajorHazardThreePersonTask = (): AxiosPromise<any> => {
  return request({
    url: '/dp/statistics/majorHazardThreePersonTask',
    method: 'get',
  });
};
/**
 * 企业综合看板
 * @returns {*}
 */
export const getComprehensiveDashboard = (query?: any): AxiosPromise<any> => {
  return request({
    url: '/dp/statistics/comprehensiveDashboard',
    method: 'get',
    params: query
  });
};
/**
 * 天气接口
 * @returns {*}
 */
export const getWeather = (query?: any): AxiosPromise<any> => {
  return request({
    url: '/dp/statistics/weather',
    method: 'get',
    params: query
  });
};