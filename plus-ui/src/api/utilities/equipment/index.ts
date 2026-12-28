import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { EquipmentVO, EquipmentForm, EquipmentQuery } from '@/api/utilities/equipment/types';

/**
 * 查询公用工程设备信息列表
 * @param query
 * @returns {*}
 */

export const listEquipment = (query?: EquipmentQuery): AxiosPromise<EquipmentVO[]> => {
  return request({
    url: '/utilities/equipment/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询公用工程设备信息列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllEquipment = (query?: EquipmentQuery): AxiosPromise<EquipmentVO[]> => {
  return request({
    url: '/utilities/equipment/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询公用工程设备信息详细
 * @param id
 */
export const getEquipment = (id: string | number): AxiosPromise<EquipmentVO> => {
  return request({
    url: '/utilities/equipment/' + id,
    method: 'get'
  });
};

/**
 * 新增公用工程设备信息
 * @param data
 */
export const addEquipment = (data: EquipmentForm) => {
  return request({
    url: '/utilities/equipment',
    method: 'post',
    data: data
  });
};

/**
 * 修改公用工程设备信息
 * @param data
 */
export const updateEquipment = (data: EquipmentForm) => {
  return request({
    url: '/utilities/equipment',
    method: 'put',
    data: data
  });
};

/**
 * 删除公用工程设备信息
 * @param id
 */
export const delEquipment = (id: string | number | Array<string | number>) => {
  return request({
    url: '/utilities/equipment/' + id,
    method: 'delete'
  });
};
