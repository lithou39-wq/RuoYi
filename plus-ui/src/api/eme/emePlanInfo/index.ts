import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { EmePlanInfoVO, EmePlanInfoForm, EmePlanInfoQuery } from '@/api/eme/emePlanInfo/types';

/**
 * 查询应急预案管理列表
 * @param query
 * @returns {*}
 */

export const listEmePlanInfo = (query?: EmePlanInfoQuery): AxiosPromise<EmePlanInfoVO[]> => {
  return request({
    url: '/eme/emePlanInfo/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询应急预案管理详细
 * @param id
 */
export const getEmePlanInfo = (id: string | number): AxiosPromise<EmePlanInfoVO> => {
  return request({
    url: '/eme/emePlanInfo/' + id,
    method: 'get'
  });
};

/**
 * 新增应急预案管理
 * @param data
 */
export const addEmePlanInfo = (data: EmePlanInfoForm) => {
  return request({
    url: '/eme/emePlanInfo',
    method: 'post',
    data: data
  });
};

/**
 * 修改应急预案管理
 * @param data
 */
export const updateEmePlanInfo = (data: EmePlanInfoForm) => {
  return request({
    url: '/eme/emePlanInfo',
    method: 'put',
    data: data
  });
};

/**
 * 删除应急预案管理
 * @param id
 */
export const delEmePlanInfo = (id: string | number | Array<string | number>) => {
  return request({
    url: '/eme/emePlanInfo/' + id,
    method: 'delete'
  });
};
/**
 * 查询所有应急预案列表
 */
export const listAllEmePlanInfo = (): AxiosPromise<EmePlanInfoVO[]> => {
  return request({
    url: '/eme/emePlanInfo/listAll',
    method: 'get'
  });
};
