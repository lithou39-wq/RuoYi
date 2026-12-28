import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { EmeOrgVO, EmeOrgForm, EmeOrgQuery } from '@/api/eme/emeInstitution/types';

/**
 * 查询应急机构列表
 * @param query
 * @returns {*}
 */

export const listEmeOrg = (query?: EmeOrgQuery): AxiosPromise<EmeOrgVO[]> => {
  return request({
    url: '/eme/emeInstitution/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询应急机构详细
 * @param id
 */
export const getEmeOrg = (id: string | number): AxiosPromise<EmeOrgVO> => {
  return request({
    url: '/eme/emeInstitution/' + id,
    method: 'get'
  });
};

/**
 * 新增应急机构
 * @param data
 */
export const addEmeOrg = (data: EmeOrgForm) => {
  return request({
    url: '/eme/emeInstitution',
    method: 'post',
    data: data
  });
};

/**
 * 修改应急机构
 * @param data
 */
export const updateEmeOrg = (data: EmeOrgForm) => {
  return request({
    url: '/eme/emeInstitution',
    method: 'put',
    data: data
  });
};

/**
 * 删除应急机构
 * @param id
 */
export const delEmeOrg = (id: string | number | Array<string | number>) => {
  return request({
    url: '/eme/emeInstitution/' + id,
    method: 'delete'
  });
};
