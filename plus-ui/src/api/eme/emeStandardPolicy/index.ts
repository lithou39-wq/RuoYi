import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { EmeStandardPolicyVO, EmeStandardPolicyForm, EmeStandardPolicyQuery } from '@/api/eme/emeStandardPolicy/types';

/**
 * 查询政策文件列表
 * @param query
 * @returns {*}
 */

export const listEmeStandardPolicy = (query?: EmeStandardPolicyQuery): AxiosPromise<EmeStandardPolicyVO[]> => {
  return request({
    url: '/eme/emeStandardPolicy/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询政策文件详细
 * @param id
 */
export const getEmeStandardPolicy = (id: string | number): AxiosPromise<EmeStandardPolicyVO> => {
  return request({
    url: '/eme/emeStandardPolicy/' + id,
    method: 'get'
  });
};

/**
 * 新增政策文件
 * @param data
 */
export const addEmeStandardPolicy = (data: EmeStandardPolicyForm) => {
  return request({
    url: '/eme/emeStandardPolicy',
    method: 'post',
    data: data
  });
};

/**
 * 修改政策文件
 * @param data
 */
export const updateEmeStandardPolicy = (data: EmeStandardPolicyForm) => {
  return request({
    url: '/eme/emeStandardPolicy',
    method: 'put',
    data: data
  });
};

/**
 * 删除政策文件
 * @param id
 */
export const delEmeStandardPolicy = (id: string | number | Array<string | number>) => {
  return request({
    url: '/eme/emeStandardPolicy/' + id,
    method: 'delete'
  });
};
