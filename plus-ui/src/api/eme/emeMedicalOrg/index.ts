import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { EmeMedicalOrgVO, EmeMedicalOrgForm, EmeMedicalOrgQuery } from '@/api/eme/emeMedicalOrg/types';

/**
 * 查询医疗机构资源列表
 * @param query
 * @returns {*}
 */

export const listEmeMedicalOrg = (query?: EmeMedicalOrgQuery): AxiosPromise<EmeMedicalOrgVO[]> => {
  return request({
    url: '/eme/emeMedicalOrg/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询医疗机构资源详细
 * @param id
 */
export const getEmeMedicalOrg = (id: string | number): AxiosPromise<EmeMedicalOrgVO> => {
  return request({
    url: '/eme/emeMedicalOrg/' + id,
    method: 'get'
  });
};

/**
 * 新增医疗机构资源
 * @param data
 */
export const addEmeMedicalOrg = (data: EmeMedicalOrgForm) => {
  return request({
    url: '/eme/emeMedicalOrg',
    method: 'post',
    data: data
  });
};

/**
 * 修改医疗机构资源
 * @param data
 */
export const updateEmeMedicalOrg = (data: EmeMedicalOrgForm) => {
  return request({
    url: '/eme/emeMedicalOrg',
    method: 'put',
    data: data
  });
};

/**
 * 删除医疗机构资源
 * @param id
 */
export const delEmeMedicalOrg = (id: string | number | Array<string | number>) => {
  return request({
    url: '/eme/emeMedicalOrg/' + id,
    method: 'delete'
  });
};
