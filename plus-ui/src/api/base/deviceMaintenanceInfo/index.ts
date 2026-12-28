import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { DeviceMaintenanceInfoVO, DeviceMaintenanceInfoForm, DeviceMaintenanceInfoQuery } from '@/api/base/deviceMaintenanceInfo/types';

/**
 * 查询装置大检修备案信息列表
 * @param query
 * @returns {*}
 */

export const listDeviceMaintenanceInfo = (query?: DeviceMaintenanceInfoQuery): AxiosPromise<DeviceMaintenanceInfoVO[]> => {
  return request({
    url: '/base/deviceMaintenanceInfo/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询装置大检修备案信息列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllDeviceMaintenanceInfo = (query?: DeviceMaintenanceInfoQuery): AxiosPromise<DeviceMaintenanceInfoVO[]> => {
  return request({
    url: '/base/deviceMaintenanceInfo/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询装置大检修备案信息详细
 * @param id
 */
export const getDeviceMaintenanceInfo = (id: string | number): AxiosPromise<DeviceMaintenanceInfoVO> => {
  return request({
    url: '/base/deviceMaintenanceInfo/' + id,
    method: 'get'
  });
};

/**
 * 新增装置大检修备案信息
 * @param data
 */
export const addDeviceMaintenanceInfo = (data: DeviceMaintenanceInfoForm) => {
  return request({
    url: '/base/deviceMaintenanceInfo',
    method: 'post',
    data: data
  });
};

/**
 * 修改装置大检修备案信息
 * @param data
 */
export const updateDeviceMaintenanceInfo = (data: DeviceMaintenanceInfoForm) => {
  return request({
    url: '/base/deviceMaintenanceInfo',
    method: 'put',
    data: data
  });
};

/**
 * 删除装置大检修备案信息
 * @param id
 */
export const delDeviceMaintenanceInfo = (id: string | number | Array<string | number>) => {
  return request({
    url: '/base/deviceMaintenanceInfo/' + id,
    method: 'delete'
  });
};
