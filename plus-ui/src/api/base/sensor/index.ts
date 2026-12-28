import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { SensorVO, SensorForm, SensorQuery } from '@/api/base/sensor/types';

/**
 * 查询传感器基础列表
 * @param query
 * @returns {*}
 */

export const listSensor = (query?: SensorQuery): AxiosPromise<SensorVO[]> => {
  return request({
    url: '/base/sensor/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询传感器基础详细
 * @param id
 */
export const getSensor = (id: string | number): AxiosPromise<SensorVO> => {
  return request({
    url: '/base/sensor/' + id,
    method: 'get'
  });
};

/**
 * 新增传感器基础
 * @param data
 */
export const addSensor = (data: SensorForm) => {
  return request({
    url: '/base/sensor',
    method: 'post',
    data: data
  });
};

/**
 * 修改传感器基础
 * @param data
 */
export const updateSensor = (data: SensorForm) => {
  return request({
    url: '/base/sensor',
    method: 'put',
    data: data
  });
};

/**
 * 删除传感器基础
 * @param id
 */
export const delSensor = (id: string | number | Array<string | number>) => {
  return request({
    url: '/base/sensor/' + id,
    method: 'delete'
  });
};

/**
 * 获取所有传感器列表
 */
export const listAllSensor = (): AxiosPromise<SensorVO[]> => {
  return request({
    url: '/base/sensor/listAll',
    method: 'get'
  });
};

