import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { DeviceStartStopInfoVO, DeviceStartStopInfoForm, DeviceStartStopInfoQuery } from '@/api/base/deviceStartStopInfo/types';

/**
 * 查询装置开停车管理列表
 * @param query
 * @returns {*}
 */

export const listDeviceStartStopInfo = (query?: DeviceStartStopInfoQuery): AxiosPromise<DeviceStartStopInfoVO[]> => {
  return request({
    url: '/base/deviceStartStopInfo/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询装置开停车管理列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllDeviceStartStopInfo = (query?: DeviceStartStopInfoQuery): AxiosPromise<DeviceStartStopInfoVO[]> => {
  return request({
    url: '/base/deviceStartStopInfo/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询装置开停车管理详细
 * @param id
 */
export const getDeviceStartStopInfo = (id: string | number): AxiosPromise<DeviceStartStopInfoVO> => {
  return request({
    url: '/base/deviceStartStopInfo/' + id,
    method: 'get'
  });
};

/**
 * 新增装置开停车管理
 * @param data
 */
export const addDeviceStartStopInfo = (data: DeviceStartStopInfoForm) => {
  return request({
    url: '/base/deviceStartStopInfo',
    method: 'post',
    data: data
  });
};

/**
 * 修改装置开停车管理
 * @param data
 */
export const updateDeviceStartStopInfo = (data: DeviceStartStopInfoForm) => {
  return request({
    url: '/base/deviceStartStopInfo',
    method: 'put',
    data: data
  });
};

/**
 * 删除装置开停车管理
 * @param id
 */
export const delDeviceStartStopInfo = (id: string | number | Array<string | number>) => {
  return request({
    url: '/base/deviceStartStopInfo/' + id,
    method: 'delete'
  });
};
