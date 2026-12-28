import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { UnitsBlacklistVO, UnitsBlacklistForm, UnitsBlacklistQuery } from '@/api/third/unitsBlacklist/types';

/**
 * 查询黑名单管理列表
 * @param query
 * @returns {*}
 */

export const listUnitsBlacklist = (query?: UnitsBlacklistQuery): AxiosPromise<UnitsBlacklistVO[]> => {
  return request({
    url: '/third/unitsBlacklist/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询黑名单管理列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllUnitsBlacklist = (query?: UnitsBlacklistQuery): AxiosPromise<UnitsBlacklistVO[]> => {
  return request({
    url: '/third/unitsBlacklist/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询黑名单管理详细
 * @param id
 */
export const getUnitsBlacklist = (id: string | number): AxiosPromise<UnitsBlacklistVO> => {
  return request({
    url: '/third/unitsBlacklist/' + id,
    method: 'get'
  });
};

/**
 * 新增黑名单管理
 * @param data
 */
export const addUnitsBlacklist = (data: UnitsBlacklistForm) => {
  return request({
    url: '/third/unitsBlacklist',
    method: 'post',
    data: data
  });
};

/**
 * 修改黑名单管理
 * @param data
 */
export const updateUnitsBlacklist = (data: UnitsBlacklistForm) => {
  return request({
    url: '/third/unitsBlacklist',
    method: 'put',
    data: data
  });
};

/**
 * 删除黑名单管理
 * @param id
 */
export const delUnitsBlacklist = (id: string | number | Array<string | number>) => {
  return request({
    url: '/third/unitsBlacklist/' + id,
    method: 'delete'
  });
};
