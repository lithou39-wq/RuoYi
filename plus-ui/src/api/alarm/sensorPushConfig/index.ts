import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { SensorPushConfigVO, SensorPushConfigForm, SensorPushConfigQuery } from './types';

/**
 * 查询传感器推送配置列表
 * @param query
 * @returns {*}
 */
export const listSensorPushConfig = (query?: SensorPushConfigQuery): AxiosPromise<SensorPushConfigVO[]> => {
  return request({
    url: '/alarm/sensorPushConfig/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询传感器推送配置详细
 * @param id
 */
export const getSensorPushConfig = (id: string | number): AxiosPromise<SensorPushConfigVO> => {
  return request({
    url: '/alarm/sensorPushConfig/' + id,
    method: 'get'
  });
};

/**
 * 新增传感器推送配置
 * @param data
 */
export const addSensorPushConfig = (data: SensorPushConfigForm) => {
  return request({
    url: '/alarm/sensorPushConfig',
    method: 'post',
    data: data
  });
};

/**
 * 修改传感器推送配置
 * @param data
 */
export const updateSensorPushConfig = (data: SensorPushConfigForm) => {
  return request({
    url: '/alarm/sensorPushConfig',
    method: 'put',
    data: data
  });
};

/**
 * 删除传感器推送配置
 * @param id
 */
export const delSensorPushConfig = (id: string | number | Array<string | number>) => {
  return request({
    url: '/alarm/sensorPushConfig/' + id,
    method: 'delete'
  });
};
