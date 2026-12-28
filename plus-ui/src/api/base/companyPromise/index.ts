import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { CompanyPromiseVO, CompanyPromiseForm, CompanyPromiseQuery } from '@/api/base/companyPromise/types';

/**
 * 查询企业承诺列表
 * @param query
 * @returns {*}
 */

export const listCompanyPromise = (query?: CompanyPromiseQuery): AxiosPromise<CompanyPromiseVO[]> => {
  return request({
    url: '/base/companyPromise/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询企业承诺列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllCompanyPromise = (query?: CompanyPromiseQuery): AxiosPromise<CompanyPromiseVO[]> => {
  return request({
    url: '/base/companyPromise/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询企业承诺详细
 * @param id
 */
export const getCompanyPromise = (id: string | number): AxiosPromise<CompanyPromiseVO> => {
  return request({
    url: '/base/companyPromise/' + id,
    method: 'get'
  });
};

/**
 * 新增企业承诺
 * @param data
 */
export const addCompanyPromise = (data: CompanyPromiseForm) => {
  return request({
    url: '/base/companyPromise',
    method: 'post',
    data: data
  });
};

/**
 * 修改企业承诺
 * @param data
 */
export const updateCompanyPromise = (data: CompanyPromiseForm) => {
  return request({
    url: '/base/companyPromise',
    method: 'put',
    data: data
  });
};

/**
 * 删除企业承诺
 * @param id
 */
export const delCompanyPromise = (id: string | number | Array<string | number>) => {
  return request({
    url: '/base/companyPromise/' + id,
    method: 'delete'
  });
};
