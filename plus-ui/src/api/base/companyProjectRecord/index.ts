import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { CompanyProjectRecordVO, CompanyProjectRecordForm, CompanyProjectRecordQuery } from '@/api/base/companyProjectRecord/types';

/**
 * 查询三同时列表
 * @param query
 * @returns {*}
 */

export const listCompanyProjectRecord = (query?: CompanyProjectRecordQuery): AxiosPromise<CompanyProjectRecordVO[]> => {
  return request({
    url: '/base/companyProjectRecord/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询三同时列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllCompanyProjectRecord = (query?: CompanyProjectRecordQuery): AxiosPromise<CompanyProjectRecordVO[]> => {
  return request({
    url: '/base/companyProjectRecord/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询三同时详细
 * @param id
 */
export const getCompanyProjectRecord = (id: string | number): AxiosPromise<CompanyProjectRecordVO> => {
  return request({
    url: '/base/companyProjectRecord/' + id,
    method: 'get'
  });
};

/**
 * 新增三同时
 * @param data
 */
export const addCompanyProjectRecord = (data: CompanyProjectRecordForm) => {
  return request({
    url: '/base/companyProjectRecord',
    method: 'post',
    data: data
  });
};

/**
 * 修改三同时
 * @param data
 */
export const updateCompanyProjectRecord = (data: CompanyProjectRecordForm) => {
  return request({
    url: '/base/companyProjectRecord',
    method: 'put',
    data: data
  });
};

/**
 * 删除三同时
 * @param id
 */
export const delCompanyProjectRecord = (id: string | number | Array<string | number>) => {
  return request({
    url: '/base/companyProjectRecord/' + id,
    method: 'delete'
  });
};
