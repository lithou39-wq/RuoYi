import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { DutyManageVO, DutyManageForm, DutyManageQuery } from '@/api/base/dutyManage/types';

/**
 * 查询值班管理列表
 * @param query
 * @returns {*}
 */

export const listDutyManage = (query?: DutyManageQuery): AxiosPromise<DutyManageVO[]> => {
  return request({
    url: '/base/dutyManage/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询值班管理列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllDutyManage = (query?: DutyManageQuery): AxiosPromise<DutyManageVO[]> => {
  return request({
    url: '/base/dutyManage/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询值班管理详细
 * @param id
 */
export const getDutyManage = (id: string | number): AxiosPromise<DutyManageVO> => {
  return request({
    url: '/base/dutyManage/' + id,
    method: 'get'
  });
};

/**
 * 新增值班管理
 * @param data
 */
export const addDutyManage = (data: DutyManageForm) => {
  return request({
    url: '/base/dutyManage',
    method: 'post',
    data: data
  });
};

/**
 * 修改值班管理
 * @param data
 */
export const updateDutyManage = (data: DutyManageForm) => {
  return request({
    url: '/base/dutyManage',
    method: 'put',
    data: data
  });
};

/**
 * 删除值班管理
 * @param id
 */
export const delDutyManage = (id: string | number | Array<string | number>) => {
  return request({
    url: '/base/dutyManage/' + id,
    method: 'delete'
  });
};
