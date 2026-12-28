import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { TiktSpaceEquipmentRecordVO, TiktSpaceEquipmentRecordForm, TiktSpaceEquipmentRecordQuery } from '@/api/tikt/tiktSpaceEquipmentRecord/types';

/**
 * 查询受限空间器具记录列表
 * @param query
 * @returns {*}
 */

export const listTiktSpaceEquipmentRecord = (query?: TiktSpaceEquipmentRecordQuery): AxiosPromise<TiktSpaceEquipmentRecordVO[]> => {
  return request({
    url: '/tikt/tiktSpaceEquipmentRecord/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询受限空间器具记录详细
 * @param id
 */
export const getTiktSpaceEquipmentRecord = (id: string | number): AxiosPromise<TiktSpaceEquipmentRecordVO> => {
  return request({
    url: '/tikt/tiktSpaceEquipmentRecord/' + id,
    method: 'get'
  });
};

/**
 * 新增受限空间器具记录
 * @param data
 */
export const addTiktSpaceEquipmentRecord = (data: TiktSpaceEquipmentRecordForm) => {
  return request({
    url: '/tikt/tiktSpaceEquipmentRecord',
    method: 'post',
    data: data
  });
};

/**
 * 修改受限空间器具记录
 * @param data
 */
export const updateTiktSpaceEquipmentRecord = (data: TiktSpaceEquipmentRecordForm) => {
  return request({
    url: '/tikt/tiktSpaceEquipmentRecord',
    method: 'put',
    data: data
  });
};

/**
 * 删除受限空间器具记录
 * @param id
 */
export const delTiktSpaceEquipmentRecord = (id: string | number | Array<string | number>) => {
  return request({
    url: '/tikt/tiktSpaceEquipmentRecord/' + id,
    method: 'delete'
  });
};

/**
 * 提交受限空间器具记录
 * @param data
 */
export const batchAddTiktSpaceEquipmentRecord = (data: any) => {
  return request({
    url: 'tikt/tiktSpaceEquipmentRecord/batchAdd',
    method: 'post',
    data: data
  });
};