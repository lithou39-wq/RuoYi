import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { EquipmentRecordVO, EquipmentRecordForm, EquipmentRecordQuery } from '@/api/base/equipmentRecord/types';

/**
 * 查询设备台账管理列表
 * @param query
 * @returns {*}
 */

export const listEquipmentRecord = (query?: EquipmentRecordQuery): AxiosPromise<EquipmentRecordVO[]> => {
  return request({
    url: '/base/equipmentRecord/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询设备台账管理列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllEquipmentRecord = (query?: EquipmentRecordQuery): AxiosPromise<EquipmentRecordVO[]> => {
  return request({
    url: '/base/equipmentRecord/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询设备台账管理详细
 * @param id
 */
export const getEquipmentRecord = (id: string | number): AxiosPromise<EquipmentRecordVO> => {
  return request({
    url: '/base/equipmentRecord/' + id,
    method: 'get'
  });
};

/**
 * 新增设备台账管理
 * @param data
 */
export const addEquipmentRecord = (data: EquipmentRecordForm) => {
  return request({
    url: '/base/equipmentRecord',
    method: 'post',
    data: data
  });
};

/**
 * 修改设备台账管理
 * @param data
 */
export const updateEquipmentRecord = (data: EquipmentRecordForm) => {
  return request({
    url: '/base/equipmentRecord',
    method: 'put',
    data: data
  });
};

/**
 * 删除设备台账管理
 * @param id
 */
export const delEquipmentRecord = (id: string | number | Array<string | number>) => {
  return request({
    url: '/base/equipmentRecord/' + id,
    method: 'delete'
  });
};
